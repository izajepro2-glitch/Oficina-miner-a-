package com.example

import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.foundation.background
import androidx.compose.foundation.layout.*
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.foundation.shape.RoundedCornerShape
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.*
import androidx.compose.material3.*
import androidx.compose.runtime.*
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clip
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.unit.dp
import androidx.compose.ui.unit.sp
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.GenerativeModel
import com.example.ui.theme.MyApplicationTheme
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : ComponentActivity() {
  override fun onCreate(savedInstanceState: Bundle?) {
    super.onCreate(savedInstanceState)
    enableEdgeToEdge()
    setContent {
      MyApplicationTheme {
        Surface(
          modifier = Modifier.fillMaxSize(),
          color = MaterialTheme.colorScheme.background
        ) {
          OfficeMainScreen()
        }
      }
    }
  }
}

@OptIn(ExperimentalMaterial3Api::class)
@Composable
fun OfficeMainScreen() {
  var selectedTab by remember { mutableStateOf(0) }
  val tabs = listOf("Proyectos", "Roles", "Oficina IA", "Guía Tablet")

  Scaffold(
    topBar = {
      TopAppBar(
        title = {
          Column {
            Text("Oficina Cursos Minería", fontWeight = FontWeight.Bold)
            Text("izajepro2-glitch/oficina-cursos-mineria", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)
          }
        },
        colors = TopAppBarDefaults.topAppBarColors(
          containerColor = MaterialTheme.colorScheme.primaryContainer,
          titleContentColor = MaterialTheme.colorScheme.onPrimaryContainer
        )
      )
    },
    bottomBar = {
      NavigationBar {
        tabs.forEachIndexed { index, title ->
          NavigationBarItem(
            icon = {
              when (index) {
                0 -> Icon(Icons.Default.Folder, contentDescription = title)
                1 -> Icon(Icons.Default.Assignment, contentDescription = title)
                2 -> Icon(Icons.Default.SmartToy, contentDescription = title)
                3 -> Icon(Icons.Default.Book, contentDescription = title)
                else -> Icon(Icons.Default.Circle, contentDescription = title)
              }
            },
            label = { Text(title) },
            selected = selectedTab == index,
            onClick = { selectedTab = index }
          )
        }
      }
    }
  ) { innerPadding ->
    Box(modifier = Modifier.padding(innerPadding)) {
      when (selectedTab) {
        0 -> ProjectsTab()
        1 -> RolesTab()
        2 -> AiOfficeTab()
        3 -> TabletGuideTab()
      }
    }
  }
}

@Composable
fun ProjectsTab() {
  var selectedFile by remember { mutableStateOf<String?>(null) }
  var fileContent by remember { mutableStateOf("") }

  val projectFiles = mapOf(
    "proyectos/seguridad-minera-basica/schema.sql" to """
      -- schema.sql: Estructura base para cursos de seguridad minera
      CREATE TABLE IF NOT EXISTS modulos (
          id INT PRIMARY KEY AUTO_INCREMENT,
          titulo VARCHAR(255) NOT NULL,
          orden INT NOT NULL,
          objetivos TEXT
      );

      CREATE TABLE IF NOT EXISTS lecciones (
          id INT PRIMARY KEY AUTO_INCREMENT,
          modulo_id INT,
          titulo VARCHAR(255) NOT NULL,
          contenido TEXT,
          FOREIGN KEY (modulo_id) REFERENCES modulos(id)
      );

      CREATE TABLE IF NOT EXISTS evaluaciones (
          id INT PRIMARY KEY AUTO_INCREMENT,
          leccion_id INT,
          pregunta TEXT NOT NULL,
          opciones JSON NOT NULL,
          respuesta_correcta INT NOT NULL,
          FOREIGN KEY (leccion_id) REFERENCES lecciones(id)
      );
    """.trimIndent(),
    "proyectos/seguridad-minera-basica/seed.sql" to """
      -- seed.sql: Datos iniciales del curso de Seguridad Minera Básica
      INSERT INTO modulos (titulo, orden, objetivos) VALUES 
      ('Introducción a los EPPs', 1, 'Conocer y usar correctamente el equipo de protección personal básico.'),
      ('Identificación de Peligros (IPERC)', 2, 'Detectar riesgos en zonas de tajo y planta.');

      INSERT INTO lecciones (modulo_id, titulo, contenido) VALUES 
      (1, 'Casco, Botas y Lentes', 'Uso obligatorio de casco con barbiquejo, botas con punta de acero y lentes de impacto.'),
      (2, 'Matriz IPERC en Terreno', 'Pasos para identificar peligros, evaluar riesgos y aplicar controles efectivos.');
    """.trimIndent(),
    "proyectos/seguridad-minera-basica/index.html" to """
      <!DOCTYPE html>
      <html lang="es">
      <head>
          <meta charset="UTF-8">
          <title>Seguridad Minera Básica - Curso Autocontenido</title>
          <style>
              body { font-family: sans-serif; margin: 0; padding: 20px; background: #f4f6f9; color: #333; }
              header { background: #1e293b; color: white; padding: 20px; border-radius: 8px; }
              .card { background: white; padding: 15px; margin-top: 15px; border-radius: 8px; box-shadow: 0 2px 4px rgba(0,0,0,0.1); }
          </style>
      </head>
      <body>
          <header>
              <h1>Seguridad Minera Básica</h1>
              <p>Módulo interactivo de capacitación en terreno</p>
          </header>
          <div class="card">
              <h2>Lección 1: EPPs Obligatorios</h2>
              <p>Verifique siempre el estado de su casco, lentes y calzado de seguridad antes de ingresar al área operativa.</p>
          </div>
      </body>
      </html>
    """.trimIndent()
  )

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text("Proyecto Activo", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))
    Card(modifier = Modifier.fillMaxWidth()) {
      Column(modifier = Modifier.padding(16.dp)) {
        Text("📁 proyectos/seguridad-minera-basica/", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
        Text("Estado: Prototipo cargado (schema.sql, seed.sql, index.html)", style = MaterialTheme.typography.bodyMedium)
      }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Text("Archivos del Proyecto", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))

    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
      items(projectFiles.keys.toList()) { filePath ->
        Card(
          onClick = {
            selectedFile = filePath
            fileContent = projectFiles[filePath] ?: ""
          },
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Code, contentDescription = null, tint = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.width(12.dp))
            Text(filePath, fontWeight = FontWeight.Medium)
          }
        }
      }
    }

    selectedFile?.let { path ->
      Spacer(modifier = Modifier.height(12.dp))
      Card(modifier = Modifier.fillMaxWidth().height(200.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Vista previa: $path", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
            IconButton(onClick = { selectedFile = null }) {
              Icon(Icons.Default.Close, contentDescription = "Cerrar")
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          Box(modifier = Modifier.weight(1f).fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp)).padding(8.dp)) {
            LazyColumn {
              item {
                Text(fileContent, style = MaterialTheme.typography.bodySmall)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun RolesTab() {
  var selectedRole by remember { mutableStateOf<String?>(null) }
  var roleContent by remember { mutableStateOf("") }

  val roles = mapOf(
    "roles/01-redactor.md" to """
      # Rol 01: Redactor
      ## Objetivo
      Generar guiones pedagógicos, objetivos claros y 3-5 lecciones de terreno con prueba corta de validación.
      ## Instrucciones
      - No usar tecnicismos innecesarios; lenguaje directo para personal operativo de minería.
      - Incluir casos prácticos de seguridad y operación real.
    """.trimIndent(),
    "roles/02-editor.md" to """
      # Rol 02: Editor
      ## Objetivo
      Verificar coherencia pedagógica y técnica del guion contrastándolo estrictamente contra `schema.sql` y `seed.sql`.
      ## Instrucciones
      - Comprobar que los datos referenciados existan en el esquema de base de datos.
      - No alterar el esquema SQL sin notificación previa.
    """.trimIndent(),
    "roles/03-integrador.md" to """
      # Rol 03: Integrador
      ## Objetivo
      Armar o actualizar el archivo `index.html` autocontenido y generar el resumen de cambios del proyecto activo.
      ## Instrucciones
      - Mantener el diseño limpio, responsivo y autocontenido (CSS incrustado).
      - Actualizar el estado en el README principal.
    """.trimIndent()
  )

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text("Roles de Agentes IA (Secuenciales)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))

    LazyColumn(verticalArrangement = Arrangement.spacedBy(8.dp), modifier = Modifier.weight(1f)) {
      items(roles.keys.toList()) { rolePath ->
        Card(
          onClick = {
            selectedRole = rolePath
            roleContent = roles[rolePath] ?: ""
          },
          modifier = Modifier.fillMaxWidth()
        ) {
          Row(
            modifier = Modifier.padding(16.dp),
            verticalAlignment = Alignment.CenterVertically
          ) {
            Icon(Icons.Default.Person, contentDescription = null, tint = MaterialTheme.colorScheme.secondary)
            Spacer(modifier = Modifier.width(12.dp))
            Text(rolePath, fontWeight = FontWeight.Bold)
          }
        }
      }
    }

    selectedRole?.let { path ->
      Spacer(modifier = Modifier.height(12.dp))
      Card(modifier = Modifier.fillMaxWidth().height(220.dp)) {
        Column(modifier = Modifier.padding(12.dp)) {
          Row(modifier = Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
            Text("Definición: $path", fontWeight = FontWeight.Bold, style = MaterialTheme.typography.bodySmall)
            IconButton(onClick = { selectedRole = null }) {
              Icon(Icons.Default.Close, contentDescription = "Cerrar")
            }
          }
          Spacer(modifier = Modifier.height(8.dp))
          Box(modifier = Modifier.weight(1f).fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp)).padding(8.dp)) {
            LazyColumn {
              item {
                Text(roleContent, style = MaterialTheme.typography.bodySmall)
              }
            }
          }
        }
      }
    }
  }
}

@Composable
fun AiOfficeTab() {
  var selectedRoleForAi by remember { mutableStateOf("Redactor") }
  var promptTopic by remember { mutableStateOf("Ventilación subterránea y gases tóxicos") }
  var aiOutput by remember { mutableStateOf("") }
  var isLoading by remember { mutableStateOf(false) }
  val coroutineScope = rememberCoroutineScope()

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text("Simulador de Oficina IA (Tablet Ready)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Text("Ejecuta un rol sobre un proyecto usando Firebase AI / Gemini API", style = MaterialTheme.typography.bodySmall, color = MaterialTheme.colorScheme.onSurfaceVariant)

    Spacer(modifier = Modifier.height(16.dp))
    OutlinedTextField(
      value = promptTopic,
      onValueChange = { promptTopic = it },
      label = { Text("Tema o Proyecto Activo") },
      modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(12.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf("Redactor", "Editor", "Integrador").forEach { role ->
        FilterChip(
          selected = selectedRoleForAi == role,
          onClick = { selectedRoleForAi = role },
          label = { Text(role) }
        )
      }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Button(
      onClick = {
        isLoading = true
        coroutineScope.launch {
          try {
            val model = Firebase.ai.generativeModel("gemini-2.5-flash")
            val systemPrompt = when (selectedRoleForAi) {
              "Redactor" -> "Actúa como Redactor experto en minería. Genera guion y 3 lecciones de terreno para el tema: $promptTopic."
              "Editor" -> "Actúa como Editor. Revisa la coherencia pedagógica y contraasta con schema.sql para el tema: $promptTopic."
              else -> "Actúa como Integrador. Genera estructura HTML autocontenido para el curso de: $promptTopic."
            }
            val response = withContext(Dispatchers.IO) {
              model.generateContent(systemPrompt)
            }
            aiOutput = response.text ?: "Sin respuesta del modelo."
          } catch (e: Exception) {
            aiOutput = "Error al conectar con la API de IA: ${e.localizedMessage}. Asegúrese de configurar la clave en el panel de secretos si es necesario."
          } finally {
            isLoading = false
          }
        }
      },
      modifier = Modifier.fillMaxWidth()
    ) {
      if (isLoading) {
        CircularProgressIndicator(modifier = Modifier.size(24.dp), color = MaterialTheme.colorScheme.onPrimary)
      } else {
        Icon(Icons.Default.PlayArrow, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Ejecutar Rol $selectedRoleForAi")
      }
    }

    Spacer(modifier = Modifier.height(16.dp))
    Card(modifier = Modifier.fillMaxWidth().weight(1f)) {
      Column(modifier = Modifier.padding(12.dp)) {
        Text("Resultado del Agente IA", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Box(modifier = Modifier.weight(1f).fillMaxWidth().background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp)).padding(8.dp)) {
          LazyColumn {
            item {
              Text(if (aiOutput.isEmpty()) "Seleccione un rol y ejecute para ver el resultado de los agentes." else aiOutput, style = MaterialTheme.typography.bodySmall)
            }
          }
        }
      }
    }
  }
}

@Composable
fun TabletGuideTab() {
  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text("Guía de Operación desde Tablet", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Spacer(modifier = Modifier.height(8.dp))

    LazyColumn(verticalArrangement = Arrangement.spacedBy(12.dp), modifier = Modifier.weight(1f)) {
      item {
        Card(modifier = Modifier.fillMaxWidth()) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text("1. Subir Prototipo desde la Web de GitHub", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("• Descomprima `respaldo-cursos-mineria.tar.gz`.\n• En el repo `izajepro2-glitch/oficina-cursos-mineria`, cree la carpeta `proyectos/seguridad-minera-basica/`.\n• Suba `schema.sql`, `seed.sql` e `index.html` directamente usando el botón 'Add file -> Upload files' en GitHub.com desde su tablet.")
          }
        }
      }
      item {
        Card(modifier = Modifier.fillMaxWidth()) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text("2. Automatización con GitHub Actions", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("• Cree el workflow `.github/workflows/run-role.yml` con `workflow_dispatch`.\n• Configure secretos necesarios en Settings > Secrets and variables > Actions si requiere API externa.")
          }
        }
      }
      item {
        Card(modifier = Modifier.fillMaxWidth()) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text("3. Reglas Clave", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("• Ejecución secuencial: 1 proyecto y 1 rol a la vez.\n• No inventar normativas ni credenciales.\n• Mantener README.md limpio sin textos rotos.")
          }
        }
      }
    }
  }
}
