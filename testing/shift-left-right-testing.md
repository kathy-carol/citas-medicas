# ⬅️➡️ Shift Left / Shift Right Testing

## ¿Qué es cada estrategia?

- **Shift Left Testing**: adelanta las pruebas y la detección de errores lo más temprano posible (análisis y desarrollo), porque corregir un defecto es mucho más barato antes de llegar a producción.
- **Shift Right Testing**: extiende la validación del sistema DESPUÉS de que ya está en producción, usando monitoreo, pruebas sintéticas, canary releases, A/B testing y observabilidad.

```
 ANÁLISIS → DESARROLLO → QA → RELEASE → PRODUCCIÓN
 |←────────── Shift Left ─────────→|←──── Shift Right ────→|
```

---

## ⬅️ Shift Left Testing

### Preguntas resueltas en Sprint Planning (HU-03, ejemplo representativo)

| # | Pregunta del QA al PO | Decisión tomada | Impacto en el requisito |
|---|---|---|---|
| 1 | ¿Puede un paciente tener más de una cita activa al mismo tiempo? | No, solo una cita activa por paciente | Se añade regla de exclusividad a los criterios de aceptación |
| 2 | ¿Con cuántas horas de anticipación se puede agendar una cita? | Mínimo 2 horas de anticipación | Validación de tiempo mínimo añadida como criterio de aceptación |
| 3 | ¿Se envía confirmación por correo al paciente? | Sí, por email y/o SMS al confirmar | Servicio de notificaciones añadido al flujo de la HU-03 |
| 4 | ¿Qué ocurre si el médico cancela disponibilidad después de confirmar? | Se notifica al paciente y se ofrece reprogramación | Nuevo flujo de contingencia añadido al backlog (HU-04) |

> **¿POR QUÉ?** Adelantar las preguntas de QA al Sprint Planning resuelve ambigüedades antes de escribir código.
>
> **¿PARA QUÉ?** Para que el pipeline de CI detecte fallas como BUG-001 en minutos durante el propio sprint.

### Pipeline CI — Etapas de Shift Left (ejemplo HU-03, Sprint 2)

| Etapa CI/CD | Actividad | Pruebas | Fallas | Resultado | Observación |
|---|---|---|---|---|---|
| Unit Tests | Pruebas unitarias del módulo de citas | 320 pruebas | 0 | Aprobado | Lógica de agendamiento validada |
| Integration Tests | Integración citas ↔ disponibilidad médicos | 85 pruebas | 2 fallas | Build bloqueado | BUG-001 detectado (doble agendamiento) |
| Static Analysis | Análisis de código del Sprint | 52 reglas verificadas | 0 | Aprobado | Sin vulnerabilidades detectadas |
| Security Scan | Escaneo de seguridad del módulo | 18 checks | 0 | Aprobado | Acceso validado por sesión activa |

Todos los defectos Shift Left (BUG-001 a BUG-005) fueron detectados en QA / pipeline CI durante los Sprints y están **cerrados**. Ver [`bugs/bugs-consolidados.md`](../bugs/bugs-consolidados.md).

---

## ➡️ Shift Right Testing (Producción, Post Sprint 2 — HU-03)

### Despliegue progresivo (Feature Toggle + Canary Release)

| Segmento | % Pacientes | Acceso | Métricas monitoreadas |
|---|---|---|---|
| Pacientes generales | 90% | Agendamiento telefónico (flujo anterior) | Comportamiento de referencia (baseline) |
| Pacientes piloto | 10% | Agendamiento en línea activado | Errores, tiempo de confirmación, citas exitosas |

| Fase | Pacientes | Duración | Criterio de avance | Error Máx. | Estado |
|---|---|---|---|---|---|
| Fase 1 – Piloto | 10% | 48 horas | Tasa de error < 1% en agendamiento | 1% | ✅ Superado |
| Fase 2 – Expansión | 30% | 48 horas | Citas confirmadas correctamente > 95% | 0.8% | ✅ Superado |
| Fase 3 – Mayoría | 70% | 24 horas | Sin degradación de rendimiento del sistema | 0.5% | 🔄 En Curso |
| Fase 4 – Total | 100% | Permanente | Todas las métricas dentro del umbral aceptable | 0.3% | ⏳ Pendiente |

> **¿POR QUÉ?** Feature Toggle y Canary Release exponen la funcionalidad a un % creciente de pacientes reales, conteniendo riesgo.
>
> **¿PARA QUÉ?** Para validar comportamiento bajo carga real de forma segura, con rollback inmediato si se supera el umbral.

### Monitoreo de métricas en producción

| Métrica | Umbral | Valor actual | Herramienta | Estado |
|---|---|---|---|---|
| Tasa de error en agendamiento | < 1% | 0.3% | Datadog | Normal |
| Tiempo de confirmación end-to-end | < 3 segundos | 1.8 seg | Grafana | Normal |
| Doble agendamiento (BUG-001) | 0 incidentes | 0 incidentes | PagerDuty | Normal |
| Notificaciones no enviadas | < 0.5% de citas | 0.1% | New Relic | Normal |
| Citas agendadas exitosamente | > 95% de intentos válidos | 97.2% | Prometheus | Normal |
| Uptime del sistema | > 99.5% | 99.8% | Grafana | Normal |

### Synthetic Testing (pruebas sintéticas)

| ID | Prueba sintética | Frecuencia | Resultado |
|---|---|---|---|
| ST-01 | Flujo completo: login → selección → confirmación de cita | Cada 15 min | PASA — 1.6 seg |
| ST-02 | Intentar agendar en horario ya ocupado | Cada 30 min | PASA — 0.9 seg |
| ST-03 | Intentar agendar con < 2 horas de anticipación | Cada 30 min | PASA — 0.7 seg |
| ST-04 | Verificar notificación de confirmación enviada | Cada 60 min | PASA — 1.1 min |
| ST-05 | Verificar agenda del médico actualizada tras cita | Cada 60 min | PASA — 2.1 seg |

> **¿POR QUÉ?** Monitoreo continuo y pruebas sintéticas cada 15-60 min detectan degradación en minutos.
>
> **¿PARA QUÉ?** Para mantener observabilidad permanente incluso sin tráfico real suficiente para detectar anomalías.

### A/B Testing — Agendamiento telefónico vs. en línea

| Variable medida | Grupo A (Telefónico) | Grupo B (En línea) | Variación | Decisión |
|---|---|---|---|---|
| Tiempo para agendar una cita | 8 minutos promedio | 2 minutos promedio | -75% | Continuar |
| Tasa de abandono del proceso | 25% abandonan la llamada | 9% abandonan el formulario | -64% | Continuar |
| Satisfacción del paciente (NPS) | 38 puntos base | 51 puntos | +13 puntos | Continuar |
| Citas canceladas / reprogramadas | 12% de citas agendadas | 8% de citas agendadas | -33% | Continuar |

> **¿POR QUÉ?** El A/B testing compara objetivamente el nuevo flujo contra el proceso telefónico con datos reales.
>
> **¿PARA QUÉ?** Para decidir, con evidencia (-75% tiempo, +13 NPS), continuar la expansión del agendamiento en línea.

### Observabilidad

| Pilar | Qué se recopila | Herramienta |
|---|---|---|
| Logs | Intentos de agendamiento, errores de validación, paciente_id, médico_id, horario, resultado, timestamp | ELK Stack / Datadog |
| Métricas | Citas/hora, tasa de error por endpoint, latencia módulo disponibilidad, notificaciones enviadas | Prometheus + Grafana |
| Trazas distribuidas | Flujo: Frontend → API Gateway → Servicio Citas → BD Disponibilidad → Servicio Notificaciones → Respuesta | Jaeger / AWS X-Ray |

### Hotfixes Post-Producción (Shift Right — HU-03)

| ID Bug | Descripción | Severidad | Origen | Rama Git | Estado |
|---|---|---|---|---|---|
| [BUG-006](../bugs/BUG-006.md) | Log no registra motivo de rechazo cuando anticipación es insuficiente | Baja | Observabilidad Producción | `hotfix/BUG-006-log-motivo-rechazo` | Abierto — Pendiente PR |
| [BUG-007](../bugs/BUG-007.md) | Latencia módulo disponibilidad sube a 4.2 seg en horas pico 7–9 AM | Media | Monitoreo Producción | `hotfix/BUG-007-latencia-pico` | En Análisis |
| [BUG-008](../bugs/BUG-008.md) | Email confirmación llega en 4.5 min superando límite de 2 minutos | Media | Synthetic Testing ST-04 | `hotfix/BUG-008-email-lento` | En Corrección |
| [BUG-009](../bugs/BUG-009.md) | Formulario agendamiento no guarda especialidad al retroceder | Media | A/B Testing | `hotfix/BUG-009-formulario-estado` | En Corrección |

> **¿POR QUÉ?** Estos defectos sólo eran detectables en producción (tráfico real, latencia de proveedores externos).
>
> **¿PARA QUÉ?** Para demostrar el valor complementario del Shift Right frente al Shift Left.

---
⬅️ [ATDD / BDD / TDD](atdd-bdd-tdd.md) · ➡️ [Bugs Consolidados](../bugs/bugs-consolidados.md)
