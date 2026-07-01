package com.citasmedicas.bdd.steps;

import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.notificaciones.ConsolaNotificacionService;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.sprint1.RegistroService;
import io.cucumber.java.Before;
import io.cucumber.java.es.Cuando;
import io.cucumber.java.es.Dado;
import io.cucumber.java.es.Entonces;
import io.cucumber.java.es.Y;

import static org.junit.jupiter.api.Assertions.*;

public class Hu01RegistroSteps {

    private PacienteRepository pacienteRepository;
    private ConsolaNotificacionService notificacionService;
    private RegistroService registroService;

    private String nombre;
    private String correo;
    private String password;
    private Paciente pacienteResultante;
    private RuntimeException errorCapturado;

    @Before
    public void setUp() {
        pacienteRepository = new PacienteRepository();
        notificacionService = new ConsolaNotificacionService();
        registroService = new RegistroService(pacienteRepository, notificacionService);
        nombre = "Paciente BDD";
        correo = "paciente.bdd." + System.nanoTime() + "@example.com";
        password = "Password1";
    }

    @Dado("un formulario de registro con datos válidos y un correo no registrado")
    public void unFormularioDeRegistroConDatosValidos() {
        // correo ya generado único en setUp()
    }

    @Dado("ya existe una cuenta registrada con el correo {string}")
    public void yaExisteUnaCuentaRegistradaConElCorreo(String correoExistente) {
        this.correo = correoExistente;
        registroService.registrar(nombre, correo, password, "70000000", "CI-BDD-1");
    }

    @Dado("un formulario de registro con una contraseña que no cumple la política de seguridad")
    public void unFormularioConPasswordDebil() {
        this.password = "1234";
    }

    @Cuando("el paciente envía el formulario de registro")
    public void elPacienteEnviaElFormularioDeRegistro() {
        try {
            pacienteResultante = registroService.registrar(nombre, correo, password, "70000001", "CI-BDD-2");
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Cuando("el paciente intenta registrarse usando ese mismo correo")
    public void elPacienteIntentaRegistrarseUsandoEseMismoCorreo() {
        try {
            registroService.registrar("Otro Paciente", correo, "Password2", "70000002", "CI-BDD-3");
        } catch (RuntimeException e) {
            errorCapturado = e;
        }
    }

    @Entonces("el sistema crea la cuenta en estado inactivo")
    public void elSistemaCreaLaCuentaEnEstadoInactivo() {
        assertNotNull(pacienteResultante);
        assertFalse(pacienteResultante.isCorreoVerificado());
    }

    @Y("el sistema envía un correo de verificación")
    public void elSistemaEnviaUnCorreoDeVerificacion() {
        assertFalse(notificacionService.getBitacora().isEmpty());
    }

    @Entonces("se muestra el error de registro {string}")
    public void seMuestraElErrorDeRegistro(String mensajeEsperado) {
        assertNotNull(errorCapturado, "Se esperaba que se lanzara una excepción de negocio");
        assertEquals(mensajeEsperado, errorCapturado.getMessage());
    }
}
