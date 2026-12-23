package com.example

import android.content.Context
import androidx.security.crypto.EncryptedSharedPreferences
import androidx.security.crypto.MasterKey
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.withContext
import org.json.JSONObject
import java.io.OutputStreamWriter
import java.net.HttpURLConnection
import java.net.URL

object GitHubDispatchClient {
  private const val PREFS_NAME = "oficina_secure_prefs"
  private const val KEY_TOKEN = "github_token"

  private const val OWNER = "izajepro2-glitch"
  private const val REPO = "Oficina-miner-a-"
  private const val WORKFLOW_FILE = "main.yml"
  private const val REF = "main"

  private fun prefs(context: Context) =
    EncryptedSharedPreferences.create(
      context,
      PREFS_NAME,
      MasterKey.Builder(context).setKeyScheme(MasterKey.KeyScheme.AES256_GCM).build(),
      EncryptedSharedPreferences.PrefKeyEncryptionScheme.AES256_GCM,
      EncryptedSharedPreferences.PrefValueEncryptionScheme.AES256_GCM
    )

  fun saveToken(context: Context, token: String) {
    prefs(context).edit().putString(KEY_TOKEN, token.trim()).apply()
  }

  fun getToken(context: Context): String? =
    prefs(context).getString(KEY_TOKEN, null)?.takeIf { it.isNotBlank() }

  fun clearToken(context: Context) {
    prefs(context).edit().remove(KEY_TOKEN).apply()
  }

  suspend fun dispatchWorkflow(
    context: Context,
    project: String,
    role: String,
    task: String
  ): Result<String> = withContext(Dispatchers.IO) {
    val token = getToken(context)
      ?: return@withContext Result.failure(IllegalStateException("Falta guardar el token de GitHub en la tablet."))

    val url = URL("https://api.github.com/repos/$OWNER/$REPO/actions/workflows/$WORKFLOW_FILE/dispatches")
    val conn = (url.openConnection() as HttpURLConnection).apply {
      requestMethod = "POST"
      connectTimeout = 15000
      readTimeout = 15000
      doOutput = true
      setRequestProperty("Accept", "application/vnd.github+json")
      setRequestProperty("Authorization", "Bearer $token")
      setRequestProperty("X-GitHub-Api-Version", "2022-11-28")
      setRequestProperty("Content-Type", "application/json; charset=utf-8")
    }

    val body = JSONObject().apply {
      put("ref", REF)
      put("inputs", JSONObject().apply {
        put("project", project)
        put("role", role)
        put("task", task)
      })
    }.toString()

    try {
      OutputStreamWriter(conn.outputStream, Charsets.UTF_8).use { it.write(body) }
      val code = conn.responseCode
      if (code in 200..299) {
        Result.success("Tarea enviada a GitHub Actions (HTTP $code).")
      } else {
        val err = conn.errorStream?.bufferedReader()?.use { it.readText() }.orEmpty()
        Result.failure(RuntimeException("GitHub respondió HTTP $code: $err"))
      }
    } catch (e: Exception) {
      Result.failure(e)
    } finally {
      conn.disconnect()
    }
  }
}
