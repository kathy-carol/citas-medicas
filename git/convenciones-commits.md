# 📝 Convención de Commits (Conventional Commits)

| Tipo | Uso principal | Ejemplo |
|---|---|---|
| `feat` | Nueva funcionalidad HU | `feat(auth): formulario registro paciente [HU-01]` |
| `fix` | Corrección de bug Shift Left | `fix(auth): bloquear login sin confirmar correo [BUG-002]` |
| `test` | Agregar / modificar pruebas | `test(appointments): TC doble agendamiento [HU-03]` |
| `refactor` | Mejora sin cambio funcional | `refactor(agenda): optimizar query agenda [HU-05]` |
| `ci` | Cambios en pipeline CI/CD | `ci(pipeline): añadir integration tests stage [HU-03]` |
| `hotfix` | Corrección crítica producción | `hotfix(appointments): optimizar índices BD [BUG-007]` |
| `docs` | Documentación del proyecto | `docs(readme): actualizar instrucciones Sprint 3` |

> **¿POR QUÉ?** Prefijar cada commit con su tipo hace el historial legible y filtrable automáticamente.
>
> **¿PARA QUÉ?** Para vincular cada commit con la historia o defecto que lo originó, cerrando la trazabilidad.

## Historial completo de commits por Sprint

### Sprint 1 — Acceso al Sistema
```
feat(auth): formulario registro paciente [HU-01]
feat(auth): validación correo y contraseña [HU-01]
feat(auth): verificación duplicados correo [HU-01]
feat(auth): envío email activación cuenta [HU-01]
test(auth): TC-1 TC-2 TC-3 registro paciente [HU-01]
fix(auth): bloquear login sin confirmar correo [BUG-002]
feat(auth): módulo autenticación login [HU-02]
feat(auth): control intentos fallidos y bloqueo [HU-02]
feat(auth): recuperación contraseña por email [HU-02]
test(auth): TC-1 TC-2 TC-3 inicio sesión [HU-02]
fix(auth): reiniciar contador tras login exitoso [BUG-003]
release: Sprint 1 — HU-01 + HU-02 entregadas
```

### Sprint 2 — Agendamiento de Citas Médicas
```
feat(appointments): selección especialidad médico horario [HU-03]
feat(appointments): validación disponibilidad horarios [HU-03]
feat(appointments): regla anticipación mínima 2h [HU-03]
feat(appointments): notificación email confirmación [HU-03]
ci(pipeline): integration tests citas-disponibilidad [HU-03]
fix(appointments): validación unicidad paciente-horario [BUG-001]
test(appointments): TC-1 TC-2 TC-3 agendamiento [HU-03]
release: Sprint 2 — HU-03 Agendamiento de Citas
```

### Sprint 3 — Cancelación y Reprogramación de Citas
```
feat(appointments): listado citas activas paciente [HU-04]
feat(appointments): acción cancelar con confirmación [HU-04]
feat(appointments): reprogramar a nuevo horario [HU-04]
feat(appointments): restricción 3h anticipación [HU-04]
feat(notifications): aviso médico al cancelar/reprogramar [HU-04]
test(appointments): TC-1 TC-2 TC-3 cancelación [HU-04]
fix(appointments): liberar horario original en BD [BUG-004]
release: Sprint 3 — HU-04 Cancelación y Reprogramación
```

### Sprint 4 — Agenda Diaria del Médico
```
feat(agenda): visualización agenda diaria médico [HU-05]
feat(agenda): filtro por fecha agenda médico [HU-05]
feat(agenda): marcar cita como Atendida o No asistió [HU-05]
test(agenda): TC-1 TC-2 TC-3 agenda diaria [HU-05]
fix(agenda): push notification tiempo real agenda [BUG-005]
release: Sprint 4 — HU-05 — Sistema Completo v2.0.0
```

### Hotfixes Shift Right (Post Sprint 2, en curso)
```
hotfix(appointments): registrar motivo de rechazo en log [BUG-006]
hotfix(appointments): optimizar índices BD disponibilidad [BUG-007]
hotfix(notifications): optimizar cola SMTP prioridad [BUG-008]
hotfix(appointments): persistir estado formulario [BUG-009]
```

---
⬅️ [Estrategia Git Flow](git-flow-estrategia.md) · ➡️ [Tags y Versiones](tags-versiones.md)
