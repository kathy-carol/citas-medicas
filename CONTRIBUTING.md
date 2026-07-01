# 🤝 Guía de Contribución

Este proyecto sigue **Git Flow Adaptado**. Antes de contribuir, revisa [`git/git-flow-estrategia.md`](git/git-flow-estrategia.md) y [`git/convenciones-commits.md`](git/convenciones-commits.md).

## Flujo para una nueva Historia de Usuario

```bash
git checkout develop
git pull origin develop
git checkout -b feature/sprint{N}-HU-{ID}
# ... desarrollo con commits Conventional Commits ...
git push origin feature/sprint{N}-HU-{ID}
# Abrir Pull Request hacia develop (requiere 1 aprobación + CI en verde)
```

## Flujo para corregir un bug detectado en QA (Shift Left)

```bash
git checkout develop
git checkout -b bugfix/BUG-{ID}-{descripcion-corta}
# ... corrección + re-ejecución de casos de prueba ...
git push origin bugfix/BUG-{ID}-{descripcion-corta}
# PR hacia develop, duración objetivo: < 48 horas
```

## Flujo para corregir un bug en producción (Shift Right)

```bash
git checkout main
git checkout -b hotfix/BUG-{ID}-{descripcion-corta}
# ... corrección urgente ...
git push origin hotfix/BUG-{ID}-{descripcion-corta}
# PR hacia main Y develop, duración objetivo: < 24 horas
```

## Flujo para cerrar un Sprint

```bash
git checkout develop
git checkout -b release/sprint{N}
# ... ajustes finales, changelog, tag ...
git tag v{X.Y.Z}-sprint{N}
git push origin release/sprint{N} --tags
# Merge hacia main (2 aprobaciones + CI) y hacia develop
```

## Reglas de commits

Usa siempre el formato: `tipo(alcance): descripción [HU-ID o BUG-ID]`

Ejemplos válidos:
```
feat(auth): formulario registro paciente [HU-01]
fix(appointments): validación unicidad paciente-horario [BUG-001]
test(agenda): TC-1 TC-2 TC-3 agenda diaria [HU-05]
```

Tipos permitidos: `feat`, `fix`, `test`, `refactor`, `ci`, `hotfix`, `docs`.

## Checklist antes de abrir un Pull Request

- [ ] El código pasa las pruebas unitarias localmente
- [ ] Se agregaron/actualizaron los casos de prueba (TC) correspondientes
- [ ] Se documentaron los criterios de aceptación (CA) verificados
- [ ] El pipeline de CI está en verde (Unit, Integration, Static, Security, BDD)
- [ ] El commit sigue la convención Conventional Commits
- [ ] Si corrige un bug, se referenció el ID (`BUG-XXX`) y se actualizó su ficha en `bugs/`

---
🏠 [Volver al README](README.md)
