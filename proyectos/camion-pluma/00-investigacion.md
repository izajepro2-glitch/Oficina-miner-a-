# Documento de revisión: Proyecto Camion‑Pluma

## 0. Limitación de la revisión

- Se dispone del material proporcionado: `00-propuesta-gg.md`.
- `brief.md` no se encuentra; el propio documento y el contexto previo indican que no hay ningún archivo `brief.md` ni documento previo en la carpeta del proyecto.
- No se realizó un listado de la carpeta del proyecto; la revisión se limita al material textual dado.

---

## 1. Resumen del tema y contexto operativo

### 1.1 Tema
Proyecto activo **Camion‑Pluma**: evaluación de la viabilidad de reemplazar vehículos pesados por camion‑pluma (vehículos pequeños) para el transporte de mineral y residuos, en minas de tamaño medio.

### 1.2 Contexto operativo (solo lo confirmado en los documentos)

- Se identifica el proyecto activo *Camion‑Pluma*.
- No existe `brief.md` ni propuesta previa; se conclue que se procede a elaborar una propuesta desde cero.
- Se consideraron tres opciones:
  - **A**: Piloto de despliegue de camion‑pluma en mina mediana.
  - **B**: Curso de formación para conductores de camion‑pluma en espacios confinados.
  - **C**: Análisis costo‑beneficio comparativo entre camion‑pluma y camiones tradicionales.
- Se seleccionó la **Opción A** como la más adecuada (impacto ambiental medible, implementación operativa factible y métricas de evaluación claras).
- **Decisión ejecutiva**: aceptar la ejecución del piloto de despliegue de camion‑pluma en dos minas de tamaño medio (**Mina X** y **Mina Y**) durante **6 meses**.
- **Público**: operadores de mina, gerentes de logística, oficiales de cumplimiento ambiental. Nivel: técnico intermedio / avanzado.
- **Presupuesto límite**: **USD 150.000** (adquisición, capacitación, monitoreo).
- **Alcance (lo que entra)**:
  - Adquisición de **30 camion‑plumas** equipados con telemetría de emisiones.
  - Diseño y planificación de rutas optimizadas para minimizar tramos de alta emisión.
  - Recolección de datos de consumo de combustible y emisiones (**CO₂, NOₓ, partículas**) antes y después del despliegue.
  - Entrenamiento inicial de **20 conductores** (2 por vehículo).
  - Informe de resultados preliminar al final del mes 6.
- **Excluye (lo que no entra)**:
  - Expansión nacional ni estudios de vida útil completo más allá de 12 meses.
  - Modificaciones de normativa laboral que alteren el programa.
  - Presupuesto adicional para estudios de ciclo de vida extendidos o cambios tecnológicos no relacionados.

---

## 2. Puntos clave y procedimientos a cubrir

### 2.1 Puntos clave confirmados

- **Proyecto y decisión**: piloto en Mina X e Mina Y, 6 meses, presupuesto límite USD 150.000.
- **Entidades**: 30 camion‑plumas con telemetría de emisiones.
- **Datos a recolectar**: consumo de combustible y emisiones (CO₂, NOₓ, partículas) antes y después del despliegue.
- **Capacitación**: 20 conductores (mes 1).
- **Monitoreo**: datos en tiempo real mediante telemetría.
- **Criterios de éxito** (todos simultáneamente; si alguno no se cumple, análisis post‑piloto para ajustar diseños o estrategias):
  1. Reducción de emisiones (CO₂/t): **≥ 10 %** frente al camión pesado de referencia.
  2. Eficiencia de combustible: **disminución media ≥ 8 % por km**.
  3. Seguridad (incidentes menores/nulos): **tasa ≤ 0.5 por 100 km** en los primeros 3 meses.
  4. Ahorro neto de costos (adquisición + combustible + mantenimiento): **≥ 5 % en el primer año**.
  5. Satisfacción del usuario (encuestas): **≥ 80 %** de conductores y operadores satisfechos.

### 2.2 Procedimientos a cubrir (derivados del documento)

1. **Selección de minas** (Mina X e Mina Y) y firma de contrato de alquiler de camion‑pluma.
2. **Capacitación** de los 20 conductores seleccionados (mes 1).
3. **Monitoreo** de datos en tiempo real mediante telemetría.
4. **Diseño y planificación de rutas** optimizadas para minimizar tramos de alta emisión.
5. **Recolección de datos** de consumo de combustible y emisiones (CO₂, NOₓ, partículas) antes y después del despliegue.
6. **Entrega de informe preliminar** al final del mes 6 y revisión de criterios.
7. **Análisis post‑piloto** si algún criterio no se alcanza (ajuste de diseños o estrategias).

---

## 3. Riesgos, errores típicos y criterios de evaluación

### 3.1 Riesgos identificados

- **Falta de brief.md**: no hay requisitos previos definidos; puede haber información operativa no capturada.
- **Discrepancia en conductores**: el alcance menciona 30 camion‑plumas con “2 por vehículo” (es decir, 60 conductores potenciales), pero solo se capacita a 20 conductores.
- **Duración del piloto vs. criterio de ahorro**: el piloto es de 6 meses, pero el criterio de “ahorro neto de costos ≥ 5 % en el primer año” implica un horizonte de 12 meses.
- **Presupuesto limitado**: USD 150.000 para 30 vehículos, capacitación y monitoreo; no se conoce el desglose ni si es suficiente.
- **Falta de línea base**: para calcular “reducción ≥ 10 %” se necesita el camión pesado de referencia y el período/km de comparación.
- **Definiciones operativas**: “tramos de alta emisión”, “rutas optimizadas” y “incidentes menores/nulos” no están especificados.
- **Cobertura de telemetría**: no se confirma qué métricas (CO₂, NOₓ, partículas) y con qué frecuencia se registran.

### 3.2 Errores típicos

- Confundir “incidentes menores/nulos” con la tasa ≤ 0.5 por 100 km.
- Interpretar “reducción de emisiones” sin comparar contra la flota de referencia.
- Asumir que los datos de emisiones son comparables entre vehículos sin estandarización.
- No definir el período base (“antes y después”) ni el kilometraje total.
- Duplicar capacitación (20 vs 60 conductores) o no alinear la asignación por vehículo.
- Tratar el piloto de 6 meses como si cumpliera el criterio de ahorro a 12 meses.

### 3.3 Criterios de evaluación (recordatorio)

| Indicador | Umbral de éxito |
|---|---|
| Reducción de emisiones (CO₂/t) | ≥ 10 % frente al camión pesado de referencia |
| Eficiencia de combustible | Disminución media ≥ 8 % por km |
| Seguridad (incidentes menores/nulos) | Tasa ≤ 0.5 por 100 km en los primeros 3 meses |
| Ahorro neto de costos (adquisición + combustible + mantenimiento) | ≥ 5 % en el primer año |
| Satisfacción del usuario (encuestas) | ≥ 80 % de conductores y operadores satisfechos |

---

## 4. Preguntas o datos pendientes por confirmar en terreno

1. **brief.md**: ¿ existe o no en la carpeta del proyecto? Si no, ¿ se requiere elaborar requisitos previos desde cero?
2. **Identificación de minas**: ¿ son las minas X e Y las correctas? ¿ sus tamaños, ubicación y capacidad de carga están definidos?
3. **Conductores**: ¿ por qué solo 20 conductores se capacitan si 30 camion‑plumas × 2 = 60? ¿ Cuál es el número real de conductores necesarios?
4. **Línea base**: ¿ cuál es el camión pesado de referencia (modelo, flota actual, ruta base, kilometraje y período de referencia)?
5. **Costos**: ¿ el presupuesto de USD 150.000 es suficiente para 30 camion‑plumas, capacitación y monitoreo? ¿ Se dispone de un desglose?
6. **Telemetría**: ¿ qué datos se registran (km, combustible, CO₂, NOₓ, partículas) y con qué frecuencia?
7. **Duración del criterio de ahorro**: ¿ el umbral “≥ 5 % en el primer año” se mide a 12 meses o el piloto se extiende a 12 meses?
8. **Definiciones operativas**: ¿ qué se entiende por “tramos de alta emisión” y por “incidentes menores/nulos”? ¿ Cómo se contabilizan (por 100 km)?
9. **Normas y requisitos de emisión**: ¿ existen normas o límites específicos para CO₂, NOₓ y partículas que deban verificarse en terreno?
10. **Entrenamiento**: ¿ se requiere certificación de seguridad para los 20 conductores (relacionado con la Opción B, no seleccionada)?