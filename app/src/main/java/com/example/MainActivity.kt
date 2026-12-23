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
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontWeight
import androidx.compose.ui.text.input.PasswordVisualTransformation
import androidx.compose.ui.text.input.VisualTransformation
import androidx.compose.ui.unit.dp
import com.example.ui.theme.MyApplicationTheme
import com.google.firebase.Firebase
import com.google.firebase.ai.ai
import com.google.firebase.ai.generativeModel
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
            Text(
              "izajepro2-glitch/Oficina-miner-a-",
              style = MaterialTheme.typography.bodySmall,
              color = MaterialTheme.colorScheme.onSurfaceVariant
            )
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
          Box(
            modifier = Modifier
              .weight(1f)
              .fillMaxWidth()
              .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
              .padding(8.dp)
          ) {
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
          Box(
            modifier = Modifier
              .weight(1f)
              .fillMaxWidth()
              .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
              .padding(8.dp)
          ) {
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
  val context = LocalContext.current
  var tokenInput by remember { mutableStateOf("") }
  var showToken by remember { mutableStateOf(false) }
  var hasSavedToken by remember { mutableStateOf(GitHubDispatchClient.getToken(context) != null) }

  var selectedRoleForAi by remember { mutableStateOf("Redactor") }
  var promptTopic by remember { mutableStateOf("Ventilación subterránea y gases tóxicos") }
  var aiOutput by remember { mutableStateOf("") }
  var isLoading by remember { mutableStateOf(false) }
  val coroutineScope = rememberCoroutineScope()

  Column(modifier = Modifier.fillMaxSize().padding(16.dp)) {
    Text("Simulador de Oficina IA (Tablet Ready)", style = MaterialTheme.typography.titleMedium, fontWeight = FontWeight.Bold)
    Text(
      "Dispara main.yml en GitHub Actions o prueba Firebase AI",
      style = MaterialTheme.typography.bodySmall,
      color = MaterialTheme.colorScheme.onSurfaceVariant
    )

    Spacer(modifier = Modifier.height(12.dp))

    // Bloque cifrado para guardar el token de GitHub solo en la tablet
    Card(modifier = Modifier.fillMaxWidth()) {
      Column(modifier = Modifier.padding(12.dp)) {
        Text(
          if (hasSavedToken) "Token GitHub: guardado en tablet" else "Token GitHub: no configurado",
          fontWeight = FontWeight.Bold,
          style = MaterialTheme.typography.bodyMedium
        )
        Spacer(modifier = Modifier.height(8.dp))
        OutlinedTextField(
          value = tokenInput,
          onValueChange = { tokenInput = it },
          label = { Text("Pegar token fine-grained (github_pat_...)") },
          singleLine = true,
          visualTransformation = if (showToken) VisualTransformation.None else PasswordVisualTransformation(),
          trailingIcon = {
            IconButton(onClick = { showToken = !showToken }) {
              Icon(
                if (showToken) Icons.Default.VisibilityOff else Icons.Default.Visibility,
                contentDescription = "Mostrar u ocultar token"
              )
            }
          },
          modifier = Modifier.fillMaxWidth()
        )
        Spacer(modifier = Modifier.height(8.dp))
        Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
          Button(
            onClick = {
              if (tokenInput.isNotBlank()) {
                GitHubDispatchClient.saveToken(context, tokenInput)
                tokenInput = ""
                hasSavedToken = true
                aiOutput = "Token guardado de forma cifrada en la tablet."
              }
            },
            modifier = Modifier.weight(1f)
          ) {
            Text("Guardar token")
          }
          if (hasSavedToken) {
            OutlinedButton(
              onClick = {
                GitHubDispatchClient.clearToken(context)
                hasSavedToken = false
                aiOutput = "Token eliminado de la tablet."
              }
            ) {
              Text("Borrar")
            }
          }
        }
      }
    }

    Spacer(modifier = Modifier.height(12.dp))
    OutlinedTextField(
      value = promptTopic,
      onValueChange = { promptTopic = it },
      label = { Text("Tema o Tarea para el Agente") },
      modifier = Modifier.fillMaxWidth()
    )

    Spacer(modifier = Modifier.height(10.dp))
    Row(horizontalArrangement = Arrangement.spacedBy(8.dp)) {
      listOf("Redactor", "Editor", "Integrador").forEach { role ->
        FilterChip(
          selected = selectedRoleForAi == role,
          onClick = { selectedRoleForAi = role },
          label = { Text(role) }
        )
      }
    }

    Spacer(modifier = Modifier.height(10.dp))
    Button(
      onClick = {
        isLoading = true
        coroutineScope.launch {
          val result = GitHubDispatchClient.dispatchWorkflow(
            context = context,
            project = "seguridad-minera-basica",
            role = selectedRoleForAi,
            task = promptTopic
          )
          aiOutput = result.fold(
            onSuccess = { "$it Revisa la pestaña Actions en GitHub." },
            onFailure = { "Error al disparar GitHub Actions: ${it.localizedMessage}" }
          )
          isLoading = false
        }
      },
      enabled = !isLoading,
      modifier = Modifier.fillMaxWidth()
    ) {
      if (isLoading) {
        CircularProgressIndicator(modifier = Modifier.size(22.dp), color = MaterialTheme.colorScheme.onPrimary)
      } else {
        Icon(Icons.Default.PlayArrow, contentDescription = null)
        Spacer(modifier = Modifier.width(8.dp))
        Text("Disparar GitHub Actions ($selectedRoleForAi)")
      }
    }

    Spacer(modifier = Modifier.height(8.dp))
    OutlinedButton(
      onClick = {
        isLoading = true
        coroutineScope.launch {
          try {
            val model = Firebase.ai.generativeModel("gemini-2.5-flash")
            val systemPrompt = when (selectedRoleForAi) {
              "Redactor" -> "Actúa como Redactor experto en minería. Genera guion y 3 lecciones de terreno para el tema: $promptTopic."
              "Editor" -> "Actúa como Editor. Revisa la coherencia pedagógica y contrasta con schema.sql para el tema: $promptTopic."
              else -> "Actúa como Integrador. Genera estructura HTML autocontenido para el curso de: $promptTopic."
            }
            val response = withContext(Dispatchers.IO) {
              model.generateContent(systemPrompt)
            }
            aiOutput = response.text ?: "Sin respuesta del modelo."
          } catch (e: Exception) {
            aiOutput = "Error Firebase AI: ${e.localizedMessage}"
          } finally {
            isLoading = false
          }
        }
      },
      enabled = !isLoading,
      modifier = Modifier.fillMaxWidth()
    ) {
      Text("Probar directo en Firebase AI")
    }

    Spacer(modifier = Modifier.height(12.dp))
    Card(modifier = Modifier.fillMaxWidth().weight(1f)) {
      Column(modifier = Modifier.padding(12.dp)) {
        Text("Estado / Resultado", fontWeight = FontWeight.Bold)
        Spacer(modifier = Modifier.height(8.dp))
        Box(
          modifier = Modifier
            .weight(1f)
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surfaceVariant, RoundedCornerShape(8.dp))
            .padding(8.dp)
        ) {
          LazyColumn {
            item {
              Text(
                if (aiOutput.isEmpty()) "Guarda tu token y toca Disparar GitHub Actions." else aiOutput,
                style = MaterialTheme.typography.bodySmall
              )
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
            Text("1. Token en la Tablet", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("• Pega el token fine-grained en Oficina IA y toca Guardar token.\n• Nunca lo escribas en el código ni en archivos del repo.")
          }
        }
      }
      item {
        Card(modifier = Modifier.fillMaxWidth()) {
          Column(modifier = Modifier.padding(16.dp)) {
            Text("2. Disparo desde la App", fontWeight = FontWeight.Bold, color = MaterialTheme.colorScheme.primary)
            Spacer(modifier = Modifier.height(4.dp))
            Text("• Elige rol y tema, luego toca Disparar GitHub Actions.\n• Verifica la ejecución en la pestaña Actions de GitHub."
