package com.citasmedicas.dominio;

import java.util.Objects;
import java.util.UUID;

/**
 * Entidad Paciente — soporta HU-01 (Registro) y HU-02 (Inicio de sesión).
 *
 * Reglas de negocio incorporadas (ver docs/product-backlog.md y sprints/sprint-1-*.md):
 *  - CA-1 HU-01: todos los campos obligatorios se validan en RegistroService.
 *  - CA-5 HU-01: la cuenta permanece inactiva (correoVerificado = false) hasta confirmar el correo.
 *  - BUG-002: mientras correoVerificado sea false, AutenticacionService debe rechazar el login.
 */
public class Paciente {

    private final String id;
    private final String nombreCompleto;
    private final String correo;
    private String passwordHash;
    private final String telefono;
    private final String documentoIdentidad;

    private boolean correoVerificado;
    private String tokenVerificacion;

    // Control de intentos fallidos — HU-02 CA-2 / BUG-003
    private int intentosFallidos;
    private long bloqueadaHastaEpochMillis;

    public Paciente(String nombreCompleto, String correo, String passwordHash,
                     String telefono, String documentoIdentidad) {
        this.id = UUID.randomUUID().toString();
        this.nombreCompleto = Objects.requireNonNull(nombreCompleto);
        this.correo = Objects.requireNonNull(correo).toLowerCase();
        this.passwordHash = Objects.requireNonNull(passwordHash);
        this.telefono = telefono;
        this.documentoIdentidad = documentoIdentidad;
        this.correoVerificado = false;
        this.intentosFallidos = 0;
        this.bloqueadaHastaEpochMillis = 0L;
    }

    public String getId() { return id; }
    public String getNombreCompleto() { return nombreCompleto; }
    public String getCorreo() { return correo; }
    public String getPasswordHash() { return passwordHash; }
    public String getTelefono() { return telefono; }
    public String getDocumentoIdentidad() { return documentoIdentidad; }

    public boolean isCorreoVerificado() { return correoVerificado; }
    public void confirmarCorreo() { this.correoVerificado = true; }

    public String getTokenVerificacion() { return tokenVerificacion; }
    public void setTokenVerificacion(String token) { this.tokenVerificacion = token; }

    public int getIntentosFallidos() { return intentosFallidos; }
    public void incrementarIntentosFallidos() { this.intentosFallidos++; }

    /** BUG-003: reinicia el contador tras un login exitoso. */
    public void reiniciarIntentosFallidos() {
        this.intentosFallidos = 0;
        this.bloqueadaHastaEpochMillis = 0L;
    }

    public boolean estaBloqueada(long ahoraEpochMillis) {
        return bloqueadaHastaEpochMillis > ahoraEpochMillis;
    }

    public void bloquearPor(long minutos, long ahoraEpochMillis) {
        this.bloqueadaHastaEpochMillis = ahoraEpochMillis + (minutos * 60_000L);
    }

    public long getBloqueadaHastaEpochMillis() { return bloqueadaHastaEpochMillis; }

    @Override
    public String toString() {
        return "Paciente{id='%s', nombre='%s', correo='%s', verificado=%s}"
                .formatted(id, nombreCompleto, correo, correoVerificado);
    }
}
