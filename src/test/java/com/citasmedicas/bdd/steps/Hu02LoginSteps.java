package com.citasmedicas.bdd.steps;

import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.seguridad.RelojSistema;
import com.citasmedicas.sprint1.AutenticacionService;
import com.citasmedicas.sprint1.RegistroService;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.*;

public class Hu02LoginSteps {

    private PacienteRepository pacienteRepository;
    private RegistroService registroService;
    private AutenticacionService autenticacionService;
    private RelojSistema reloj;

    private Paciente paciente;
    private final String correo = "login.bdd." + System.nanoTime() + "@example.com";
    private final String passwordCorrecta = "Password1";

    private String tokenSesion;
    private RuntimeException errorCapturado;

    @Before
    public void setUp() {
        pacienteRepository = new PacienteRepository();
        ConsolaNotificacionService notificacionService = new ConsolaNotificacionService();
        reloj = new RelojSistema();
        reloj.fijarEn(LocalDateTime.of(2026, 7, 6, 8, 0));

        registroService = new RegistroService(pacienteRepository, notificacionService);
        autenticacionService = new AutenticacionService(pacienteRepository, notificacionService, reloj);
    }

    @Dado("el paciente está registrado y con correo confirmado")
    public void elPacienteEstaRegistradoYConCorreoConfirmado() {
        paciente = registroService.registrar("Paciente Login BDD", correo, passwordCorrecta, "1", "CI-BDD-LOGIN");
        registroService.confirmarCorreo(paciente.getId(), paciente.getTokenVerificacion());
    }

    @Dado("el paciente ha fallado 3 intentos de inicio de sesión consecutivos")
    public void elPacienteHaFallado3IntentosDeInicioDeSesionConsecutivos() {
        elPacienteEstaRegistradoYConCorreoConfirmado();
        for (int i = 0; i < 3; i++) {
            try {
                autenticacionService.iniciarSesion(correo, "password-incorrecta");
            } catch (RuntimeException ignored) {
                // se esperan 3 fallos de credenciales antes del bloqueo
            }
        }
    }

    @Cuando("ingresa el correo y la contraseña correctos")
    public void ingresaElCorreoYLaContrasenaCorrectos() {
        try {
            tokenSesion = autenticacionService.iniciarSesion(correo, passwordCorrecta);
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Cuando("ingresa una contraseña incorrecta")
    public void ingresaUnaContrasenaIncorrecta() {
        try {
            autenticacionService.iniciarSesion(correo, "password-incorrecta");
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Cuando("intenta iniciar sesión nuevamente")
    public void intentaIniciarSesionNuevamente() {
        try {
            autenticacionService.iniciarSesion(correo, passwordCorrecta);
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Entonces("el sistema lo autentica y le entrega un token de sesión")
    public void elSistemaLoAutenticaYLeEntregaUnTokenDeSesion() {
        assertNotNull(tokenSesion);
        assertFalse(tokenSesion.isBlank());
    }

    @Entonces("se muestra el error de autenticación {string}")
    public void seMuestraElErrorDeAutenticacion(String mensajeEsperado) {
        assertNotNull(errorCapturado, "Se esperaba que se lanzara una excepción de autenticación");
        assertEquals(mensajeEsperado, errorCapturado.getMessage());
    }
}
