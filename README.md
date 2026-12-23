# Oficina-miner-a- (V.1)

Repositorio híbrido que combina una **oficina secuencial de agentes IA** (vía GitHub Actions + `scripts/run_agent.py`) y una **app Android en Kotlin / Material 3** (`app/`, Gradle), operada y revisada desde tablet o navegador[span_1](start_span)[span_1](end_span).

- **Repo:** `izajepro2-glitch/Oficina-miner-a-` (rama `main`)[span_2](start_span)[span_2](end_span)
- **Lenguajes principales:** HTML (~82.8%), Kotlin (~13.3%), Python (~3.9%)[span_3](start_span)[span_3](end_span)

---

## Estructura actual

```text
.
├── .github/workflows/   # Automatización (main.yml / pipeline por turnos)
├── app/                 # App Android (Kotlin + Material 3)
├── docs/briefs/         # Briefs y documentación de apoyo
├── gradle/              # Wrapper y configuración Gradle
├── proyectos/           # Proyectos activos y salidas del agente
├── roles/               # Definición de roles secuenciales
├── scripts/             # run_agent.py y utilidades
├── .env.example
├── .gitignore
├── build.gradle.kts
├── gradle.properties
├── gradlew
├── metadata.json
└── settings.gradle.kts
