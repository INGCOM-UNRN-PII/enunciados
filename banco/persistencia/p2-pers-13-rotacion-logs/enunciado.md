# Gestor de logs con rotación automática por tamaño

Implementá en el paquete `ar.unrn` la clase `LogRotativo` que escriba líneas en un archivo base (ej. `app.log`) y rote los archivos cuando el tamaño del archivo base alcance o supere `maxBytes`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class LogRotativo {
    + <<create>> LogRotativo(Path, long, int)
    + escribir(String) : void
  }
}
```

## Requisitos

- `public LogRotativo(Path archivoBase, long maxBytes, int maxBackups)`:
  - `maxBytes > 0`, `maxBackups >= 1`. Si no, lanza `IllegalArgumentException`.
- `public void escribir(String linea)`:
  - Si `linea == null` o `linea.isBlank()`, lanza `IllegalArgumentException`.
  - Si `archivoBase` ya existe y su tamaño más la nueva línea (en bytes UTF-8) supera `maxBytes`, rota primero:
    - `app.log.<maxBackups>` se descarta si existe.
    - `app.log.i` se mueve a `app.log.(i+1)` para `i` desde `maxBackups - 1` hasta `1`.
    - `app.log` se mueve a `app.log.1`.
  - Luego agrega la línea (con salto de línea) en `archivoBase`.
