# Requisitos en `deckard` para soportar Java y OOP

Este documento detalla las adaptaciones necesarias en `deckard` para validar, ejecutar, empaquetar y publicar bancos de ejercicios de **Programación 2 (Java y Programación Orientada a Objetos)** sin depender de las asunciones actuales orientadas a C (`solucion.c`, `<id>.h`, `gcc`, `ripley`).

---

## 1. Esquema y carga multiarchivo (`core/models.py`, `core/bank.py`, `core/esquema.py`)

Actualmente `cargar_ejercicio` busca un único `solucion.c` y `<id>.h`, y `Ejercicio` no carga árboles de archivos fuente desde disco.

- **Selector de lenguaje y toolchain en `ejercicio.yaml`:**
  - Agregar `lenguaje` (valores iniciales: `"c"` por omisión, `"java"`).
  - Agregar `toolchain` o `herramienta_build` (`"javac"`, `"gradle"`, `"maven"`) y `version_jdk` opcional (ej. `21`).
- **Carga de proyectos multiarchivo:**
  - En Java cada clase/interfaz/enum pública reside en un archivo `.java` homónimo dentro de su jerarquía de paquetes (`ar/unrn/.../*.java`).
  - Soportar directorios convencionales por ejercicio:
    - `solucion/` (árbol `src/main/java/...` o paquetes directos) en lugar de un único `solucion.c`.
    - `starter/` (esqueletos, interfaces, excepciones base provistas, `build.gradle`, `settings.gradle`, `config/checkstyle/`, `config/pmd/`).
    - `tests/` con suites JUnit (`*Test.java`, incluyendo tests de arquitectura y tests de contrato) además de archivos de datos (`.txt`, `.csv`, etc.).
- **Contratos OOP en lugar de `FuncionSpec`:**
  - `FuncionSpec` modela funciones libres de C (`retorno`, `parametros`, `nombre`) y genera cabeceras `.h`.
  - Para OOP hace falta modelar contratos de tipo: paquetes, clases/interfaces/enums/records, constructores, firmas de métodos, genéricos (`<T>`), excepciones declaradas (`throws`) y reglas de arquitectura (ej. clases de dominio sin `System.out`, uso de excepciones de cátedra `UNRNException`/`UNRNRuntimeException`, contratos Javadoc `@contract.pre` / `@contract.post`).

---

## 2. Validación estática (`core/lint_banco.py`, `core/signature_checker.py`, `cli/bank_reports.py`)

- **Detección de solución y pruebas (`falta-solucion`, `sin-pruebas`):**
  - Reconocer como solución válida la presencia de archivos `.java` bajo `solucion/` (no solo `solucion.c`).
  - Reconocer como pruebas válidas archivos `*Test.java` bajo `tests/` o `src/test/java` (no solo `tests/*.in` o `tests_funciones`).
- **Chequeo de firmas (`signature_checker.py`):**
  - Bifurcar `verificar_firmas_ejercicio` por `ej.lenguaje`: no aplicar `_extraer_firmas_de_codigo_c()` sobre código Java.
  - Si se valida API pública en Java, hacerlo compilando con `javac` o inspeccionando clases/interfaces/métodos (por ejemplo con AST/reflexión o `javap`).
- **Compilación de starter (`--compilar` en `cli/bank_reports.py::_starter_no_compila`):**
  - En lugar de volcar `starter_code` a un `.c` temporal y llamar a `gcc -std=c11 -c`, compilar el árbol `starter/` completo con `javac` (o `./gradlew compileJava` / `gradle testClasses`) para resolver dependencias entre paquetes e interfaces.
- **Reglas de estilo por lenguaje (`temas.yaml`):**
  - El bloque `reglas:` actual aplica regex sobre C (`0x3004h`, `0x3020h`). Para Java conviene soportar reglas equivalentes (Checkstyle/PMD o regex sobre archivos `.java`) sin exigir reglas de C.

---

## 3. Ejecución de pruebas y verificación (`core/verify.py`, `core/function_runner.py`, `core/doctor.py`)

- **Runner Java / JUnit 5:**
  - `function_runner.py` arma un `harness.c` único y compila con `gcc`. Para Java hace falta un runner que compile `solucion/` + `starter/` (interfaces/excepciones provistas) + `tests/*Test.java` con `javac` o Gradle (`gradle test`), ejecute JUnit Platform (`junit-platform-console-standalone` o Gradle) y parsee el XML/JSON de resultados por caso de prueba.
- **Verificación (`verify.py`):**
  - Cuando `lenguaje == "java"`, evitar delegar a `ripley check` si `ripley` solo soporta C, o definir el adaptador correspondiente si `ripley` incorpora backend Java/Gradle.
- **Diagnóstico de entorno (`core/doctor.py`):**
  - Parametrizar las herramientas requeridas según el `lenguaje` del banco (`javac`, `java`, `gradle`/`mvn`), sin exigir `gcc` en bancos exclusivamente Java.

---

## 4. Empaquetado `.ripkg` y starters (`core/pack.py`, `core/starter_zip.py`)

- **`manifest.toml` y toolchain en `.ripkg` (`core/pack.py`):**
  - `empaquetar_ejercicio` fija `compiler_executable = "gcc"`, `DEFAULT_COMPILER_FLAGS = ["-std=c11", "-Wall", "-Wextra", "-Werror", "-pedantic"]` y `DEFAULT_CHECKS` de C (`sanitizers.asan`, `sanitizers.ubsan`, `antipattern.malloc_cast`, `antipattern.strlen_allocation`, `style.allman`).
  - Para Java, `manifest.toml` debe permitir `compiler`/`toolchain` (`javac` / `gradle` / `maven`), versión de JDK y checks propios de Java (ej. Checkstyle, PMD, tests de arquitectura).
  - `payload/` debe poder incluir la estructura multiarchivo del starter (`src/main/java/...`, `src/test/java/...`, `build.gradle`, `settings.gradle`, `config/`) en lugar de buscar únicamente `<id>.h` y `tests/*.in`.
- **Generación de starters (`starter_zip.py`, `exportar_starter_repo`):**
  - Reemplazar la generación fija de `main.c` + `Makefile` (`CC = gcc`) + `ripley.toml` por una plantilla Gradle/Maven con paquetes `src/main/java` y `src/test/java` y soporte de `diagrama.plantuml` cuando el enunciado lo incluya.

---

## 5. Sitio HTML, Markdown y themes (`core/sitio_html.py`, `templates/`, `themes/`)

- **Resaltado de sintaxis y campos JSON (`core/sitio_html.py`):**
  - `pagina_ejercicio` llama `resaltar(cabecera, "c")` y `resaltar(ej.solucion_c, "c")` de forma fija, y `json_ejercicio` expone `cabecera_h` y `solucion_c`.
  - Parametrizar el lexer de Pygments según `ej.lenguaje` (`"java"` cuando corresponda) y soportar múltiples archivos en las secciones de código/solución (mostrando ruta relativa de paquete por pestaña o bloque).
- **Textos de plantillas y theme `unrn-p2`:**
  - `core/sitio_html.py` fija `TITULO_POR_OMISION = "Banco de ejercicios — Programación 1"` cuando `temas.yaml` no define `titulo:` en su raíz.
  - `themes/default/templates/index.html` (línea 6) y `ejercicio.html` (y `templates/ejercicio.md`) contienen textos fijos referidos a C (*"Ejercicios prácticos de C..."*, *"Ver la solución en C"*). Deben parametrizarse por lenguaje/configuración del banco (por ejemplo mediante campos en `temas.yaml` como `descripcion:` / `lenguaje:`).
  - `themes/default` solo permite categorizar el catálogo por `unidad` (desde `unidades:` en `temas.yaml`), `tema`, `bloom`, `dificultad` y `tag`. Conviene soportar filtros/facetas configurables (por ejemplo `cursada`/año o `subtema`/`familia` de patrones) sin sobrecargar `tags`.
  - Incorporar el theme `unrn-p2` en `deckard` (análogo a `unrn-p1`, con identidad visual de Programación 2 y enlace a `INGCOM-UNRN-PII`).
