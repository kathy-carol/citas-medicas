package com.citasmedicas.seguridad;

import java.time.Clock;
import java.time.LocalDateTime;
import java.time.ZoneId;

/**
 * Envoltura sobre {@link Clock} para poder inyectar una "hora actual" fija en las
 * pruebas unitarias (necesario para validar de forma determinística las reglas de
 * anticipación mínima de HU-03 CA-4 y HU-04 CA-2, sin depender del reloj real del
 * sistema en el momento de ejecutar los tests).
 */
public class RelojSistema {

    private Clock clock;

    public RelojSistema() {
        this.clock = Clock.systemDefaultZone();
    }

    public RelojSistema(Clock clock) {
        this.clock = clock;
    }

    public LocalDateTime ahora() {
        return LocalDateTime.now(clock);
    }

    /** Utilidad de pruebas: fija el reloj a un instante exacto. */
    public void fijarEn(LocalDateTime instante) {
        this.clock = Clock.fixed(instante.atZone(ZoneId.systemDefault()).toInstant(), ZoneId.systemDefault());
    }
}
