# Informe de Investigación Técnica – Proyecto `conduccion-4x4-mina`
**Rol:** 00-investigador | **Estado:** En ejecución | **Fecha:** 2026-12-23  
**Fuentes base:** `00-propuesta-gg.md` (Decisión Ejecutiva + Alcance), `status.json` (Pipeline activo)  
**Nota metodológica:** *No se inventan decretos, leyes, normas técnicas ni datos exactos no presentes en los archivos. Todo lo que no esté explícitamente confirmado en el contexto se marca como **[PENDIENTE DE VERIFICACIÓN HUMANA]**.*

---

## 1. Resumen del Tema y Contexto Operativo

| Elemento | Detalle Confirmado en `00-propuesta-gg.md` |
|----------|--------------------------------------------|
| **Programa** | Capacitación y evaluación de **conducción defensiva y respuesta a emergencias** en vehículos 4x4 en entorno minero. |
| **Enfoque** | Prevención de incidentes, protocolos de emergencia, cumplimiento normativo, evaluación práctica certificada. |
| **Público** | Operadores de flota, conductores de turno, supervisores de seguridad, personal de mantenimiento ligero que opere 4x4 en sitio. |
| **Nivel** | Operativo – Básico a Intermedio (requiere experiencia mínima en manejo, no formación técnica avanzada). |
| **Formato** | Módulos teórico-prácticos + evaluación de competencias con checklist y simulación. Entregables: manual de bolsillo, material de refuerzo, reporte de hallazgos post-evaluación. |
| **Criterios de calidad (brújula del pipeline)** | Alineamiento normativo (refs. validadas), viabilidad práctica (validada por operador senior), tasa aprobación ≥80%, satisfacción ≥4/5, reporte en ≤48h. |

**Contexto operativo inferido:**  
- Entorno: Mina a cielo abierto (terrenos irregulares, polvo, lluvia, barro, pendientes).  
- Vehículos: 4x4 livianos/medianos (pick-ups, SUVs, vehículos de apoyo). **No** incluye camiones >40 t ni maquinaria pesada.  
- Riesgos críticos identificados en la propuesta: colisión, volcamiento, varado, fallos de comunicación en emergencia.  

---

## 2. Puntos Clave y Procedimientos a Cubrir (Según Alcance Aprobado)

| Módulo / Área | Contenido Requerido (según propuesta) | Nivel de Detalle Esperado |
|---------------|----------------------------------------|----------------------------|
| **A. Normativa y Marco Legal** | Citar normativas oficiales: MINEM (Perú), OSHA (referencia internacional), normativas locales de seguridad minera. | **Mínimo 1 referencia validada por módulo**. [PENDIENTE: números de decreto, resoluciones, estándares ISO/SAE aplicables]. |
| **B. Inspección Pre-Operativa** | Checklist estandarizado: neumáticos, fluidos, frenos, dirección, luces, espejos, elementos de seguridad (botiquín, extintor, triángulos), reporte de anomalías. | Formato de checklist listo para uso en campo (papel/app). |
| **C. Conducción Defensiva en Terreno Minero** | • Lectura de terreno y adaptación de velocidad.<br>• Manejo en polvo, lluvia, barro, pendientes (subida/bajada), cruce de zanjas.<br>• Distancia de seguimiento, puntos ciegos, uso de radios/bandas. | Ejercicios prácticos con conos/señalización o VR básica. |
| **D. Protocolos de Emergencia (Escenarios Simulados)** | 1. **Colisión**: frenado de emergencia, evasión, protección de ocupantes, reporte.<br>2. **Volcamiento**: estabilización, salida segura, conteo de personas, comunicación.<br>3. **Varado**: auto-recuperación (cabrestante, tablas, aireación neumáticos), solicitud de apoyo.<br>4. **Comunicación con Centro de Control**: códigos, reporte de posición, estado de heridos, activación de plan de emergencia. | Cada escenario con **guion de simulación**, roles (conductor, copiloto, observador), criterios de decisión correcta/incorrecta. |
| **E. Evaluación Práctica de Competencias** | Checklist de competencias observables + rúbrica de escenarios. Umbral: ≥80% decisiones correctas en simulación; tiempo de respuesta ≤ estándar definido. | Hoja de evaluación individual + acta grupal. |
| **F. Material de Apoyo** | Manual de bolsillo (resumen visual), fichas de refuerzo, señalética para área de práctica. | Formato imprimible y/o digital offline. |

---

## 3. Riesgos, Errores Típicos y Criterios de Evaluación (Para Redactor/Editor)

| Riesgo / Error Típico | Impacto en el Programa | Mitigación / Criterio de Control (Editor) |
|------------------------|------------------------|-------------------------------------------|
| **Referencias normativas genéricas o inventadas** | Falla en criterio “Alineamiento normativo” (auditoría ±0 omisiones). | **Editor debe exigir cita exacta** (número de norma, artículo, versión). Marcar `[VERIFICAR]` si no hay fuente. |
| **Escenarios de simulación no ejecutables** (requieren grúa, VR avanzada, personal médico) | Falla en “Viabilidad práctica” (validación operador senior). | Redactor debe diseñar con **recursos mínimos**: conos, cinta, radios, 1-2 vehículos, botiquín. Validación previa obligatoria. |
| **Lenguaje técnico inconsistente** (unidades: psi vs bar, km/h vs m/s, torque en Nm vs kgf·m) | Confusión en terreno, rechazo de operadores. | Editor: **unificar a SI + unidades locales usuales** (ej. presión neumáticos en psi + kPa). Glosario obligatorio. |
| **Checklist pre-operativa genérica (no específica 4x4 mina)** | Omite ítems críticos: protector de cárter, snorkel, estado de reductora, bloqueos. | Investigador debe proveer **lista maestra validada por mantenimiento de sitio**. |
| **Evaluación sin rúbrica observable** (subjetiva) | Tasa de aprobación inflada / disputas. | Redactor: **rúbrica binaria (Sí/No) + escala 1-3 por decisión crítica**. Editor: prueba de consistencia entre evaluadores. |
| **Omisión de procedimientos de comunicación de emergencia** (códigos, canales, escalamiento) | Fallo en escenario “Comunicación con Centro de Control”. | Incluir **tarjeta de códigos de emergencia** en manual de bolsillo. |
| **Material de refuerzo solo teórico** | Baja retención, puntuación post-capacitación <4/5. | Integrar **infografías, videos cortos (≤3 min), tarjetas de bolsillo** por escenario. |

**Criterios de evaluación del investigador (auto-chequeo antes de pasar a redactor):**
- [ ] Cada módulo tiene ≥1 referencia normativa **identificada y localizable** (aunque pendiente de validación legal).  
- [ ] Lista de recursos para prácticas confirmada con oficina de capacitación (vehículos, área, conos, radios, botiquines).  
- [ ] Escenarios de emergencia mapeados a **decisiones observables** (no “actuar con prudencia”).  
- [ ] Checklist pre-operativa alineada a ficha técnica del vehículo 4x4 estándar del sitio.  
- [ ] Preguntas pendientes (Sección 4) documentadas y derivadas a verificación humana.

---

## 4. Preguntas y Datos Pendientes por Confirmar en Terreno (Críticos para Redactor)

| # | Tema | Pregunta / Dato Requerido | Responsable de Verificación | Prioridad |
|---|------|---------------------------|----------------------------|-----------|
| **1** | **Normativa MINEM** | ¿Cuáles son los **Decretos Supremos, Resoluciones Directorales o Directivas** vigentes que regulan tránsito interno, vehículos 4x4 y conducción defensiva en la unidad minera objetivo? (Ej. DS 023-2017-EM, RM 140-2014-MEM, otras). | Asesor Legal / SSOMA | **ALTA** |
| **2** | **Normativa Local / Cliente** | ¿El cliente (minera contratante) tiene **Procedimiento Interno (PI) o Instructivo** propio de conducción 4x4 / manejo defensivo / emergencias viales? ¿Código de colores para radios? | Supervisor SSOMA / Capacitación | **ALTA** |
| **3** | **Estándar OSHA / Internacional** | ¿Se exige referenciar **OSHA 1910.178 (Powered Industrial Trucks)**, **MSHA Part 56/57**, **ISO 39001**, **SAE J1194** u otro? ¿Cuál es el estándar corporativo adoptado? | Ingeniero de Seguridad / HSE Corporativo | **MEDIA** |
| **4** | **Flota 4x4 Estándar** | Marca/modelo/año predominante, **tipo de tracción** (4x4 permanente, conectable, bloqueos), **neumáticos estándar** (medida, presión en frío/caliente), **equipamiento de emergencia** obligatorio a bordo. | Jefe de Mantenimiento / Flota | **ALTA** |
| **5** | **Área de Práctica** | ¿Existe **pista de manejo off-road** designada? Dimensiones, pendientes máximas, tipo de suelo, disponibilidad de agua/barro controlado. ¿O se usa VR/simulador? ¿Cuántos vehículos disponibles simultáneos? | Jefe de Capacitación / Operaciones | **ALTA** |
| **6** | **Checklist Pre-Operativa Actual** | ¿Hay **formato vigente** (papel o app) que deba respetarse/actualizarse? ¿Ítems obligatorios vs opcionales? | Planificador de Mantenimiento | **ALTA** |
| **7** | **Protocolos de Emergencia Vigentes** | Códigos de radio (ej. “Código 3”, “Mayday”, “Cero-Cero”), **canal de emergencia**, procedimiento de **evacuación de ruta**, contacto con enfermería/bomberos internos, formato de reporte de incidente vial. | Centro de Control / Brigada | **ALTA** |
| **8** | **Tiempos Estándar de Respuesta** | ¿Cuál es el **tiempo objetivo** (KPI) para: reporte de emergencia, llegada de apoyo, evacuación de herido? (Requerido para criterio “tiempo de respuesta ≤ estándar”). | HSE / Gerencia Operaciones | **MEDIA** |
| **9** | **Población Objetivo Real** | Número estimado de participantes por cohorte, **turnos** (diurno/nocturno), **idioma** (español, quechua, aimara), nivel de lectura/escritura para diseño de manual de bolsillo. | RRHH / Capacitación | **MEDIA** |
| **10** | **Historial de Incidentes 4x4 (Últimos 24 meses)** | Tipología (volcamiento, colisión, atropello, varado crítico), causas raíz, lecciones aprendidas. Para anclar casos reales en simulación. | Investigador de Incidentes / SSOMA | **ALTA** |
| **11** | **Certificación / Acreditación** | ¿El programa debe alinearse a **competencia certificada** (ej. SINEACE, TECSUP, Bureau Veritas, entidad propia)? ¿Formato de certificado/carnet? | Gerente Capacitación / Calidad | **MEDIA** |
| **12** | **Recursos Pedagógicos Disponibles** | Proyector, pantalla, pizarra, impresora para manuales, vehículos de práctica, radios UHF/VHF, botiquines, extintores, elementos de recuperación (cintas, grilletes, pala, compresor). | Logística Capacitación | **ALTA** |

---

## 5. Entregables de este Rol (Para pasar a `01-redactor`)

1. **Matriz de Normativas Aplicables** (borrador con referencias identificadas + columna `[ESTADO: Confirmada / Pendiente / No Aplica]`).  
2. **Catálogo de Escenarios de Emergencia** (4 escenarios base + 2 variantes c/u) con: objetivo, condiciones iniciales, decisiones observables, criterio de éxito, recursos necesarios.  
3. **Checklist Pre-Operativa Maestra 4x4 Mina** (ítems técnicos + administrativos + de emergencia).  
4. **Lista de Recursos Validados** (vehículos, área, materiales) firmada por Jefe de Capacitación / Operaciones.  
5. **Registro de Preguntas Pendientes** (esta Sección 4) para seguimiento semanal hasta cierre de redacción.

---

**Firma del Investigador Técnico**  
`00-investigador` – Pipeline `conduccion-4x4-mina` – 2026-12-23  
*Documento listo para revisión del Gerente General y habilitación del rol `01-redactor`.*