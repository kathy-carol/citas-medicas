package com.citasmedicas.sprint1;

import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.excepciones.CampoObligatorioException;
import com.citasmedicas.excepciones.CorreoYaRegistradoException;
import com.citasmedicas.excepciones.PasswordDebilException;
import com.citasmedicas.notificaciones.NotificacionService;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.seguridad.PasswordEncoder;

import java.util.UUID;

/**
 * Sprint 1 — HU-01: "Como paciente quiero registrarme en el sistema para poder
 * acceder a los servicios de citas médicas".
 *
 * Criterios de Aceptación implementados (ver sprints/sprint-1-acceso-sistema.md):
 *  CA-1: completar todos los campos obligatorios.
 *  CA-2: el correo no debe estar previamente registrado.
 *  CA-3: la contraseña debe cumplir la política de seguridad.
 *  CA-4: se debe enviar un correo de verificación tras el registro.
 *  CA-5: la cuenta no se activa hasta confirmar el correo.
 */
public class RegistroService {

    private final PacienteRepository pacienteRepository;
    private final NotificacionService notificacionService;

    public RegistroService(PacienteRepository pacienteRepository, NotificacionService notificacionService) {
        this.pacienteRepository = pacienteRepository;
        this.notificacionService = notificacionService;
    }

    public Paciente registrar(String nombreCompleto, String correo, String password,
                               String telefono, String documentoIdentidad) {
        // CA-1
        requerido(nombreCompleto, "nombreCompleto");
        requerido(correo, "correo");
        requerido(password, "password");
        requerido(telefono, "telefono");
        requerido(documentoIdentidad, "documentoIdentidad");

        // CA-2
        if (pacienteRepository.existeCorreo(correo)) {
            throw new CorreoYaRegistradoException(correo);
        }

        // CA-3
        if (!PasswordEncoder.cumplePoliticaSeguridad(password)) {
            throw new PasswordDebilException();
        }

        Paciente paciente = new Paciente(nombreCompleto, correo, PasswordEncoder.hash(password),
                telefono, documentoIdentidad);

        // CA-4 / CA-5: se genera token de verificación y la cuenta queda inactiva hasta confirmarlo
        String token = UUID.randomUUID().toString();
        paciente.setTokenVerificacion(token);
        pacienteRepository.guardar(paciente);
        notificacionService.enviarVerificacionCorreo(paciente.getCorreo(), token);

        return paciente;
    }

    /** CA-5: confirma el correo y activa la cuenta. Corrige el escenario que BUG-002 explotaba. */
    public void confirmarCorreo(String pacienteId, String token) {
        Paciente paciente = pacienteRepository.buscarPorId(pacienteId)
                .orElseThrow(() -> new IllegalArgumentException("Paciente no encontrado: " + pacienteId));
        if (token != null && token.equals(paciente.getTokenVerificacion())) {
            paciente.confirmarCorreo();
        } else {
            throw new IllegalArgumentException("Token de verificación inválido");
        }
    }

    private void requerido(String valor, String nombreCampo) {
        if (valor == null || valor.isBlank()) {
            throw new CampoObligatorioException(nombreCampo);
        }
    }
}
