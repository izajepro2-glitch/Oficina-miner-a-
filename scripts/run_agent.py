#!/usr/bin/env python3
import os
import sys
import json
import time
import urllib.request
import urllib.error
import datetime

MAX_CHARS_PER_FILE = 12000

def clean_html_output(text):
    cleaned = text.strip()
    if cleaned.startswith("```"):
        lines = cleaned.splitlines()
        if lines and lines[0].startswith("```"):
            lines = lines[1:]
        if lines and lines[-1].strip() == "```":
            lines = lines[:-1]
        cleaned = "\n".join(lines).strip()
    return cleaned

def call_ai_api(system_prompt, user_content):
    api_key = (os.getenv("AI_API_KEY") or "").strip()
    base_url = (os.getenv("AI_BASE_URL") or "https://api.groq.com/openai/v1/chat/completions").strip()
    model = (os.getenv("AI_MODEL") or "llama-3.3-70b-versatile").strip()

    if not api_key:
        print("Error critico: AI_API_KEY no esta configurada en Secrets -> Actions.")
        sys.exit(1)

    payload = {
        "model": model,
        "messages": [
            {"role": "system", "content": system_prompt},
            {"role": "user", "content": user_content},
        ],
        "temperature": 0.3,
    }

    last_err = None
    for attempt in range(1, 4):
        req = urllib.request.Request(
            base_url,
            data=json.dumps(payload).encode("utf-8"),
            headers={
                "Content-Type": "application/json",
                "Authorization": f"Bearer {api_key}",
            },
            method="POST",
        )
        try:
            with urllib.request.urlopen(req, timeout=90) as resp:
                data = json.loads(resp.read().decode("utf-8"))
                content = data["choices"][0]["message"]["content"]
                if not content or len(content.strip()) < 15:
                    raise ValueError("Respuesta vacia o incompleta.")
                return content
        except urllib.error.HTTPError as e:
            last_err = f"HTTP {e.code}: {e.read().decode('utf-8', errors='ignore')[:300]}"
            if e.code in (429, 500, 502, 503, 504) and attempt < 3:
                time.sleep(attempt * 5)
                continue
            break
        except Exception as e:
            last_err = str(e)
            if attempt < 3:
                time.sleep(attempt * 3)
                continue
            break

    print(f"Error al invocar la API de IA: {last_err}")
    sys.exit(1)

def main():
    project = (os.getenv("PROJECT_NAME") or "").strip()
    role_file = (os.getenv("ROLE_NAME") or "").strip()

    if not project or not role_file:
        print("Error: faltan PROJECT_NAME o ROLE_NAME.")
        sys.exit(1)

    proj_dir = os.path.join("proyectos", project)
    os.makedirs(proj_dir, exist_ok=True)

    role_path = os.path.join("roles", f"{role_file}.md")
    if not os.path.exists(role_path):
        print(f"Error: no existe {role_path}")
        sys.exit(1)

    with open(role_path, "r", encoding="utf-8") as f:
        system_prompt = f.read()

    context_parts = []
    for filename in sorted(os.listdir(proj_dir)):
        filepath = os.path.join(proj_dir, filename)
        if os.path.isfile(filepath) and filename != "estado.json":
            with open(filepath, "r", encoding="utf-8", errors="ignore") as pf:
                raw = pf.read()
            if len(raw) > MAX_CHARS_PER_FILE:
                raw = raw[:MAX_CHARS_PER_FILE] + "\n... [TRUNCADO POR LIMITE DE CONTEXTO] ..."
            context_parts.append(f"\n--- ARCHIVO: {filename} ---\n{raw}\n")

    user_prompt = (
        f"Proyecto activo: {project}\n"
        f"Contexto previo:\n{''.join(context_parts)}\n"
        "Ejecuta tu rol estrictamente."
    )

    ai_output = call_ai_api(system_prompt, user_prompt)

    if "01-redactor" in role_file:
        output_filename = "01-guion.md"
    elif "02-editor" in role_file:
        output_filename = "02-revision.md"
    elif "03-integrador" in role_file:
        output_filename = "index.html"
        ai_output = clean_html_output(ai_output)
    else:
        output_filename = "salida-agente.md"

    output_path = os.path.join(proj_dir, output_filename)
    with open(output_path, "w", encoding="utf-8") as f:
        f.write(ai_output)

    model_used = (os.getenv("AI_MODEL") or "llama-3.3-70b-versatile").strip()
    estado = {
        "ultimo_rol": role_file,
        "entregable_generado": output_filename,
        "fecha_utc": datetime.datetime.now(datetime.timezone.utc).isoformat(),
        "modelo": model_used,
        "resumen_corto": f"{role_file} -> {output_filename}",
    }
    with open(os.path.join(proj_dir, "estado.json"), "w", encoding="utf-8") as f:
        json.dump(estado, f, indent=2, ensure_ascii=False)

    print(f"OK: {output_path} y estado.json actualizados.")

if __name__ == "__main__":
    main()
