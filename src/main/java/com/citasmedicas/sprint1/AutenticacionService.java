package com.citasmedicas.sprint1;

import com.citasmedicas.dominio.Paciente;
import com.citasmedicas.excepciones.CorreoNoConfirmadoException;
import com.citasmedicas.excepciones.CredencialesInvalidasException;
import com.citasmedicas.excepciones.CuentaBloqueadaException;
import com.citasmedicas.notificaciones.NotificacionService;
import com.citasmedicas.repositorio.PacienteRepository;
import com.citasmedicas.seguridad.PasswordEncoder;
import com.citasmedicas.seguridad.RelojSistema;

import java.util.UUID;

/**
 * Sprint 1 — HU-02: "Como paciente quiero iniciar sesión para acceder a mi cuenta".
 *
 * Criterios de Aceptación implementados (ver sprints/sprint-1-acceso-sistema.md):
 *  CA-1: ingresar correo y contraseña válidos para acceder.
 *  CA-2: bloqueo temporal (15 min) tras 3 intentos fallidos consecutivos.
 *  CA-3: opción "Olvidé mi contraseña".
 *  CA-4: contraseñas encriptadas (ver PasswordEncoder).
 *  CA-5: al iniciar sesión exitosamente, se devuelve un token de sesión / acceso al panel.
 *
 * Correcciones de defectos incorporadas:
 *  BUG-002 (HU-01): se rechaza el login si el correo aún no fue confirmado.
 *  BUG-003 (HU-02): el contador de intentos fallidos se reinicia tras un login exitoso.
 */
public class AutenticacionService {

    private static final int MAX_INTENTOS_FALLIDOS = 3;
    private static final long MINUTOS_BLOQUEO = 15;

    private final PacienteRepository pacienteRepository;
    private final NotificacionService notificacionService;
    private final RelojSistema reloj;

    public AutenticacionService(PacienteRepository pacienteRepository,
                                 NotificacionService notificacionService,
                                 RelojSistema reloj) {
        this.pacienteRepository = pacienteRepository;
        this.notificacionService = notificacionService;
        this.reloj = reloj;
    }

    /** CA-1, CA-2, CA-5. Devuelve un token de sesión simple (UUID) al autenticar correctamente. */
    public String iniciarSesion(String correo, String password) {
        Paciente paciente = pacienteRepository.buscarPorCorreo(correo)
                .orElseThrow(CredencialesInvalidasException::new);

        long ahora = epochMillis();

        if (paciente.estaBloqueada(ahora)) {
            throw new CuentaBloqueadaException();
        }

        // BUG-002: bloquear login si el correo no ha sido confirmado
        if (!paciente.isCorreoVerificado()) {
            throw new CorreoNoConfirmadoException();
        }

        if (!PasswordEncoder.coincide(password, paciente.getPasswordHash())) {
            paciente.incrementarIntentosFallidos();
            if (paciente.getIntentosFallidos() >= MAX_INTENTOS_FALLIDOS) {
                paciente.bloquearPor(MINUTOS_BLOQUEO, ahora);
            }
            throw new CredencialesInvalidasException();
        }

        // BUG-003: reiniciar contador de intentos fallidos tras un login exitoso
        paciente.reiniciarIntentosFallidos();

        return UUID.randomUUID().toString(); // token de sesión — CA-5
    }

    /** CA-3: solicita recuperación de contraseña enviando un enlace al correo del paciente. */
    public String solicitarRecuperacionPassword(String correo) {
        Paciente paciente = pacienteRepository.buscarPorCorreo(correo)
                .orElseThrow(() -> new IllegalArgumentException("Correo no registrado: " + correo));
        String token = UUID.randomUUID().toString();
        notificacionService.enviarRecuperacionPassword(paciente.getCorreo(), token);
        return token;
    }

    private long epochMillis() {
        return reloj.ahora().atZone(java.time.ZoneId.systemDefault()).toInstant().toEpochMilli();
    }
}
