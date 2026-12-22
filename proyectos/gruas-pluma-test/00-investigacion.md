# Documento de Revisión Técnica – Proyecto `gruas-ploma-test`

## 1. Resumen del tema y contexto operativo

### 1.1 Tema
- Según `brief.md`, el tema es: **“Curso de operación segura de camión grúa pluma, estrobado y estabilizadores en faena”**.
- Según `00-propuesta-gg.md`, el tema se formaliza como un curso de operación segura de camión grúa pluma, estrobado y estabilizadores en faena, con enfoque práctico, evaluable y con criterios de aprobación claros.

### 1.2 Contexto operativo
- **Proyecto activo:** `gruas-ploma-test` (según `00-propuesta-gg.md`).
- **Documento base:** `brief.md`.
- La propuesta valida que el curso es necesario, técnicamente viable y alineado con las exigencias de seguridad operativa en faenas mineras e industriales. Se autoriza el desarrollo del módulo de capacitación.
- **Público objetivo:** operadores de camión grúa, señaleros, supervisores de seguridad y personal de faena involucrado en levantamiento y movimiento de cargas.
- **Nivel:** operativo / certificación de refresco. Requiere conocimientos básicos de seguridad en obra y familiaridad con equipos de elevación. No está dirigido a ingenieros de diseño estructural ni técnicos de mantenimiento avanzado.
- **Prerrequisitos:** ninguno formal, pero se recomienda haber completado inducción de seguridad general en faena.

### 1.3 Archivos revisados
- `brief.md`
- `00-propuesta-gg.md`
- No se encontraron otros archivos en el contexto proporcionado; se requiere verificar si hay más en el directorio del proyecto.

---

## 2. Puntos clave y procedimientos a cubrir

### 2.1 Alcance confirmado (SÍ)
1. Componentes y terminología del camión grúa pluma (boom, cabrestante, bloque, estabilizadores).
2. Inspección pre-operativa (checklist diaria y reporte de anomalías).
3. Lectura y aplicación del gráfico de capacidad (load chart) bajo condiciones estáticas.
4. Estrobado y nivelación de estabilizadores sobre superficies de faena (tierras, grava, pilotes).
5. Factores de riesgo críticos: terreno inestable, sobrecarga, viento operativo, ángulo de carga, ceguera operativa.
6. Señalización y comunicación estandarizada (manos, radio, códigos verbales).
7. Procedimientos de emergencia: cese de operación, descenso controlado, reporte de incidentes.

### 2.2 Alcance confirmado (NO)
- Diseño estructural o cálculo de fatigue del boom.
- Hidráulica avanzada o reparación de sistemas.
- Operación de grúas torre, móviles de mayor tonelaje o equipos no contemplados en el módulo.
- Cumplimiento legal detallado por jurisdicción (será mapeado pero no es contenido didáctico principal).
- Entrenamiento de operadores certificados por autoridad externa (el curso provee aprobación interna de competencia operativa básica).

### 2.3 Criterios de calidad para la evaluación (según tabla de `00-propuesta-gg.md`)
- **Precisión técnica:** los datos de capacidad, ángulos y procedimientos deben coincidir con la hoja de datos del fabricante y normativas mineras vigentes (ej. MSHA, normativas locales de seguridad en obra).
- **Enfoque práctico:** al menos el 60% del contenido debe ser aplicable en campo inmediato (checklists, escenarios, señales). Teoría al servicio de acción.
- **Validación de evaluación:** debe existir un instrumento de evaluación (quiz + observación práctica) que mida competencias concretas (lectura de load chart, montaje de estabilizadores, identificación de riesgos).
- **Alineación normativa:** el contenido debe mapearse a como mínimo 3 artículos/sectiones de la normativa de seguridad aplicable a la faena.
- **Claridad didáctica:** lenguaje libre de ambigüedades, diagramas claros, estructura modular para fácil actualización.
- **Aprobación de riesgos:** los riesgos identificados en el módulo deben estar alineados con el Plan de Prevención de Riesgos (PPR) de la oficina.

### 2.4 Prioridades y restricciones
- **Prioridad alta:** seguridad de la operación sobre terreno de faena + lectura correcta de load chart.
- **Prioridad media:** protocolos de estrobado ante condiciones de suelo variables.
- **Restricción de enfoque:** mantener el módulo dentro del universo de camión grúa pluma de tonelaje medio-alto (hasta 100t approx.), sin dispersión a otros tipos de grúas sin autorización específica.

### 2.5 Próximos pasos (confirmados)
- **Investigador:** reunir documentación técnica del modelo de grúa asignado a `gruas-ploma-test`, normativas de seguridad aplicables y checklist de inspección pre-operativa.
- **Redactor:** diseñar el currículo modular (teoría + práctica + evaluación) bajo los criterios definidos.
- **Gerente General:** revisar borrador a los 5 días hábiles para validación de alineación normativa y aprobación de alcance final.

---

## 3. Riesgos, errores típicos y criterios de evaluación

### 3.1 Riesgos explícitos (confirmados)
- Volcadura por sobrecarga o terreno cedeante.
- Colisión con estructuras o personal por ceguera operativa.
- Uso inadecuado de estabilizadores (ángulo, apoyo superficial).
- Falta de comunicación en operaciones críticas.
- Además, en “factores de riesgo críticos”: terreno inestable, sobrecarga, viento operativo, ángulo de carga, ceguera operativa.

### 3.2 Errores típicos (requiere aclaración)
Los archivos no enumeran errores típicos; se infiere que los siguientes son comunes dado los riesgos, pero requieren confirmación:
- Lectura incorrecta del load chart (sobrecarga bajo condiciones no contempladas).
- Montaje de estabilizadores con ángulos o apoyo inadecuados.
- Falta de estrobado o nivelación cuando el suelo es variable.
- Comunicación deficiente en operaciones críticas (señales/códigos no estandarizados).
- Omisión de la inspección pre-operativa o reporte de anomalías.

### 3.3 Criterios de evaluación (reiterados)
- Precisión técnica, enfoque práctico (≥60%), validación de evaluación (quiz + observación práctica), alineación normativa (≥3 artículos/sectiones), claridad didáctica, aprobación de riesgos (alineados con PPR).

---

## 4. Preguntas o datos pendientes por confirmar en terreno

### A. Identificación del modelo
- ¿Qué modelo específico de camión grúa pluma está asignado al proyecto `gruas-ploma-test`?
- ¿Cuál es su tonelaje? El texto dice “hasta 100t approx.”, pero no se confirma el valor exacto ni si es un límite o un rango.

### B. Datos técnicos
- ¿Dónde está la hoja de datos del fabricante (capacidad, ángulos, load chart) para el modelo asignado?
- ¿Cuáles son los valores exactos de capacidad y ángulos para las condiciones de faena (tierras, grava, pilotes)?

### C. Normativa
- ¿Qué normativas específicas aplican (MSHA, normativas locales, otras)? El texto menciona “MSHA” como ejemplo, pero no se confirma su aplicación.
- ¿Cuáles son los artículos/sectiones exactos para el mapeo (se requiere al menos 3)?
- ¿Cuál es el PPR de la oficina y cómo se alinea con los riesgos del módulo?

### D. Contenido operativo
- ¿Cuál es el checklist de inspección pre-operativa (qué elementos, frecuencia, formato de reporte)?
- ¿Qué señales y códigos verbales se estandarizan (qué se especifica)?
- ¿Qué procedimientos de emergencia se detallan (cese de operación, descenso controlado, reporte de incidentes)?
- ¿Qué competencias concretas debe medir el instrumento de evaluación (quiz + observación práctica)?

### E. Requisitos y proceso
- ¿La inducción de seguridad general en faena es un requisito formal o solo recomendación?
- ¿Cuál es el entregable del curso (documentación, certificación, material didáctico)?
- ¿Hay más archivos en el directorio del proyecto (notas, documentos de referencia) que deban revisarse?

---

## 5. Discriminación: confirmado vs. requiere verificación humana

| Tema | Confirmado en archivos | Requiere verificación humana |
|------|------------------------|-------------------------------|
| Proyecto activo | `gruas-ploma-test` | – |
| Tema del curso | “Curso de operación segura de camión grúa pluma, estrobado y estabilizadores en faena” | – |
| Alcance SÍ | Lista de 7 ítems | – |
| Alcance NO | Lista de 5 ítems | – |
| Criterios de calidad | 6 criterios con descripciones | – |
| Universo de tonelaje | “tonelaje medio-alto (hasta 100t approx.)” | Modelo exacto asignado; valor exacto de tonelaje |
| Datos técnicos | Se menciona “hoja de datos del fabricante” y “load chart” | Valores exactos, load chart, ángulos, condiciones |
| Normativa | Mención de MSHA y normativas locales como ejemplo | Identificar normativas aplicables y artículos/sectiones exactos |
| PPR | Se menciona “Plan de Prevención de Riesgos (PPR) de la oficina” | Detalle del PPR y su alineación |
| Checklist pre-operativa | Se menciona “checklist de inspección pre-operativa” | Elementos, frecuencia, formato de reporte |
| Instrumento de evaluación | “quiz + observación práctica” | Diseño del instrumento y competencias concretas |
| Señalización/comunicación | “manos, radio, códigos verbales” | Especificaciones de señales y códigos |
| Procedimientos de emergencia | “cese de operación, descenso controlado, reporte de incidentes” | Detalle de procedimientos |
| Inducción de seguridad | Se recomienda (no formal) | Si es requisito formal o solo recomendación |