# Oficina Cursos Minería

Repositorio de producción y publicación de cursos técnicos para minería, operado desde tablet con **GitHub Actions** (`main.yml`) y publicado en **GitHub Pages**.

## Cursos del catálogo
- **Izaje en minería** — Maniobras, aparejos, camión pluma / grúa y seguridad operacional.
- **Seguridad en minería** — EPPs, control de riesgos (IPERC) y estándares en faena.
- **Conducción de camioneta (en curso)** — Operación 4x4 en rajo/planta, puntos ciegos, fatiga y checklist previo.

## Estructura del repositorio
- `proyectos/<nombre-curso>/` — `schema.sql`, `seed.sql` e `index.html` autocontenido.
- `roles/` — Definiciones secuenciales (`redactor`, `editor`, `integrador`).
- `.github/workflows/main.yml` — Ejecución manual y remota (`workflow_dispatch`) con `project`, `role` y `tarea`.
- `app/` — Cliente Android (Kotlin / Compose) con token GitHub guardado cifrado en la tablet (`EncryptedSharedPreferences`).

## Operación desde tablet
1. Disparar `main.yml` desde la app Android o desde **Actions → Oficina de Agentes IA Secuencial → Run workflow**.
2. Esperar el cierre de la corrida (1 proyecto y 1 rol a la vez; `pipeline-completo` tarda ~13–17 min).
3. Verificar el despliegue en **Actions → pages-build-deployment** y revisar el resultado en GitHub Pages.

## Reglas de trabajo
- **Secuencial:** no lanzar corridas encima del mismo proyecto mientras esté en curso.
- **Seguridad:** nunca guardar tokens (`github_pat_...`) ni credenciales en el código o en archivos del repo.
- **Trazabilidad:** no inventar normativas ni modificar esquemas SQL sin respaldo.
