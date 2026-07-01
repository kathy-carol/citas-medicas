# 📖 Glosario para Principiantes

Esta hoja explica en lenguaje simple cada término técnico o metodológico que aparece a lo largo del documento (Scrum, Kanban, ATDD, BDD, TDD, Shift Left/Right, Git Flow, CI/CD). No es necesario leerla de corrido: puede usarse como referencia rápida mientras se revisan los Sprints.

| Término | Explicación en lenguaje simple |
|---|---|
| **Scrum** | Marco de trabajo para gestionar proyectos de forma iterativa, dividiendo el trabajo en bloques de tiempo cortos llamados Sprints, con roles definidos (Product Owner, Scrum Master, equipo de desarrollo). |
| **Sprint** | Periodo corto y fijo (en este proyecto, cada Sprint entrega una o más Historias de Usuario) al final del cual se entrega un incremento de producto funcional. |
| **Kanban** | Método visual de gestión del flujo de trabajo basado en un tablero con columnas (en este proyecto: Pendiente, En Desarrollo, Desarrollo Finalizado, En QA, En Proceso, UAT, Aprobado, Finalizado). Cada tarjeta representa una tarea que avanza de izquierda a derecha. |
| **Tablero Kanban de 8 columnas** | El camino completo que recorre cada Historia de Usuario: 1) Pendiente, 2) En Desarrollo, 3) Desarrollo Finalizado, 4) En QA, 5) En Proceso (si hubo un bug), 6) UAT, 7) Aprobado, 8) Finalizado. |
| **Product Backlog** | Lista priorizada de todo el trabajo pendiente del proyecto (en este caso, las Historias de Usuario HU-01 a HU-05), ordenada según el valor de negocio. |
| **Historia de Usuario (HU)** | Descripción breve de una funcionalidad desde el punto de vista del usuario, con el formato "Como [rol] quiero [acción] para [beneficio]". |
| **Criterio de Aceptación (CA)** | Condición específica y verificable que una Historia de Usuario debe cumplir para considerarse terminada (Definición de Terminado). |
| **Product Owner (PO)** | Persona responsable de priorizar el Backlog y representar la voz del negocio/usuario ante el equipo. |
| **Scrum Master** | Persona que facilita el proceso Scrum, elimina impedimentos y asegura que el equipo siga las prácticas acordadas. |
| **Daily Scrum** | Reunión corta y diaria del equipo donde cada persona comenta qué hizo, qué hará y si tiene impedimentos. |
| **ATDD (Acceptance Test-Driven Development)** | Práctica en la que los Criterios de Aceptación se definen ANTES de programar, en conjunto con negocio, desarrollo y QA, para que todos compartan el mismo entendimiento de "terminado". |
| **BDD (Behavior-Driven Development)** | Práctica que describe el comportamiento esperado del sistema en escenarios "Given-When-Then" (Dado-Cuando-Entonces), en lenguaje natural comprensible para todo el equipo, no solo para programadores. |
| **TDD (Test-Driven Development)** | Práctica de programación en la que primero se escribe una prueba automatizada que falla, luego el código mínimo para que pase, y después se mejora el código (ciclo Rojo-Verde-Refactor). |
| **Shift Left Testing** | Estrategia que adelanta las pruebas y la detección de errores lo más temprano posible (análisis y desarrollo), porque corregir un defecto es mucho más barato antes de llegar a producción. |
| **Shift Right Testing** | Estrategia que extiende la validación del sistema DESPUÉS de que ya está en producción, usando monitoreo, pruebas sintéticas, canary releases, A/B testing y observabilidad. |
| **UAT (User Acceptance Testing)** | Pruebas de Aceptación de Usuario: validación final realizada por usuarios reales (pacientes, médicos) y el Product Owner, confirmando que el sistema resuelve su necesidad real de negocio, no solo que funciona técnicamente. |
| **Code Review** | Revisión del código realizada por otro integrante del equipo (un "par") antes de continuar, buscando errores, malas prácticas o mejoras posibles. |
| **Build** | Proceso automático que compila/empaqueta el código para verificar que no tiene errores de construcción antes de pasar a pruebas. |
| **Pipeline CI/CD** | Secuencia automatizada de pasos (compilar, probar, analizar, desplegar) que se ejecuta cada vez que se sube código nuevo, evitando intervención manual y detectando errores rápidamente. |
| **CI (Integración Continua)** | Práctica de integrar el código de todo el equipo frecuentemente (varias veces al día) en una rama compartida, ejecutando pruebas automáticas en cada integración. |
| **CD (Entrega/Despliegue Continuo)** | Práctica de mantener el código siempre listo (o automáticamente desplegado) para producción una vez que pasa todas las validaciones del pipeline. |
| **Git Flow** | Convención de trabajo con ramas en Git que define cómo y cuándo crear ramas de tipo feature, bugfix, hotfix y release, y hacia dónde se integran (develop o main). |
| **Rama feature** | Rama de corta duración donde se desarrolla una Historia de Usuario específica, partiendo de "develop" y volviendo a "develop" al terminar. |
| **Rama bugfix / hotfix** | Rama de muy corta duración para corregir un defecto. "bugfix" corrige errores detectados antes de producción (Shift Left); "hotfix" corrige errores ya en producción (Shift Right), partiendo de "main". |
| **Rama release** | Rama que reúne todo lo desarrollado en un Sprint para prepararlo y publicarlo como una versión oficial hacia "main" y "develop". |
| **Pull Request (PR)** | Solicitud formal para fusionar (mergear) una rama dentro de otra, que normalmente requiere revisión de código y que el pipeline de CI pase en verde antes de aprobarse. |
| **Conventional Commits** | Convención para escribir mensajes de commit con un prefijo que indica el tipo de cambio (feat, fix, test, refactor, ci, hotfix, docs), facilitando un historial legible y filtrable. |
| **Tag de versión / Versionado Semántico** | Etiqueta inmutable (ej. v1.0.0) que marca un punto exacto del código como referencia para auditoría o rollback. Sigue el patrón MAYOR.MENOR.PARCHE: MAYOR cambia con hitos grandes, MENOR con nuevas funcionalidades (releases de Sprint), PARCHE con correcciones (hotfix). |
| **Rollback** | Acción de volver el sistema a una versión anterior (mediante su tag) cuando un cambio reciente provocó un problema grave en producción. |
| **Canary Release** | Estrategia de despliegue progresivo en producción: la nueva funcionalidad se activa primero para un pequeño porcentaje de usuarios y, si no hay errores, se aumenta gradualmente hasta el 100%. |
| **Feature Toggle** | Interruptor que permite activar o desactivar una funcionalidad en producción sin necesidad de desplegar código nuevo, útil para pruebas controladas (Shift Right). |
| **Synthetic Testing (pruebas sintéticas)** | Pruebas automáticas que simulan el comportamiento de un usuario real sobre el sistema en producción, de forma periódica, para detectar problemas antes que los usuarios reales. |
| **A/B Testing** | Técnica que muestra dos versiones distintas de una funcionalidad a distintos grupos de usuarios en producción para comparar cuál funciona mejor. |
| **Observabilidad** | Capacidad de entender el estado interno de un sistema en producción a partir de sus datos externos (logs, métricas, trazas), útil para diagnosticar problemas. |
| **KPI (Key Performance Indicator)** | Indicador clave de desempeño: una métrica concreta y medible que se usa para evaluar si un proceso (en este caso, el control de versiones o la calidad) está funcionando como se espera. |
| **Severidad / Prioridad de un bug** | La Severidad mide el impacto técnico del defecto (Alta, Media, Baja); la Prioridad (P1, P2, P3) indica el orden en que debe atenderse, considerando también el impacto de negocio. |

---
⬅️ [Volver al README](../README.md) · ➡️ [Product Backlog](product-backlog.md)
