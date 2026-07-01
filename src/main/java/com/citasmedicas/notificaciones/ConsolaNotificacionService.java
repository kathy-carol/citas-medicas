package com.citasmedicas.notificaciones;

import java.util.ArrayList;
import java.util.List;

/**
 * Implementación de referencia que "envía" notificaciones registrándolas en consola
 * y en una bitácora en memoria (útil para verificarlas desde las pruebas — Shift Left).
 */
public class ConsolaNotificacionService implements NotificacionService {

    private final List<String> bitacora = new ArrayList<>();

    @Override
    public void enviarVerificacionCorreo(String correoDestino, String tokenVerificacion) {
        String msg = "[EMAIL] Verificación de cuenta -> %s | token=%s".formatted(correoDestino, tokenVerificacion);
        registrar(msg);
    }

    @Override
    public void enviarRecuperacionPassword(String correoDestino, String tokenRecuperacion) {
        String msg = "[EMAIL] Recuperación de contraseña -> %s | token=%s".formatted(correoDestino, tokenRecuperacion);
        registrar(msg);
    }

    @Override
    public void enviarConfirmacionCita(String correoDestino, String detalleCita) {
        String msg = "[EMAIL] Confirmación de cita -> %s | %s".formatted(correoDestino, detalleCita);
        registrar(msg);
    }

    @Override
    public void notificarMedico(String medicoId, String mensaje) {
        String msg = "[NOTIFICACION MEDICO] medicoId=%s | %s".formatted(medicoId, mensaje);
        registrar(msg);
    }

    private void registrar(String mensaje) {
        bitacora.add(mensaje);
        System.out.println(mensaje);
    }

    public List<String> getBitacora() {
        return bitacora;
    }
}
