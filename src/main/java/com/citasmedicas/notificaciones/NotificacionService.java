package com.citasmedicas.notificaciones;

/**
 * Abstracción del módulo de notificación por correo (HU-01 CA-4, HU-02 recuperación
 * de contraseña, HU-03 CA-3 confirmación, HU-04 CA-4 aviso al médico).
 * Se define como interfaz para poder sustituirla en tests (Shift Left) y en
 * producción por un proveedor real de correo/SMS (Shift Right) sin tocar los servicios.
 */
public interface NotificacionService {

    void enviarVerificacionCorreo(String correoDestino, String tokenVerificacion);

    void enviarRecuperacionPassword(String correoDestino, String tokenRecuperacion);

    void enviarConfirmacionCita(String correoDestino, String detalleCita);

    void notificarMedico(String medicoId, String mensaje);
}
