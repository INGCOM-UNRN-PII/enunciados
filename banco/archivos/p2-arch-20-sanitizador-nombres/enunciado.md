# Sanitización de nombres de archivo y prevención de path traversal

Implementá `SanitizadorRutas` en `ar.unrn`:

1. `public String sanitizarNombre(String nombre)`:
   - Si `nombre == null || nombre.isBlank()`, lanza `IllegalArgumentException`.
   - Reemplaza cualquier carácter que NO sea letra ASCII (`a-z`, `A-Z`), dígito (`0-9`), punto (`.`), guión (`-`) o guión bajo (`_`) por `_`.
   - Colapsa múltiples `_` consecutivos en uno solo.
   - Si el resultado empieza o termina con `.` o es `"."` o `".."`, o queda vacío tras limpiar, lanza `IllegalArgumentException`.
2. `public Path resolverSeguro(Path directorioBase, String rutaRelativa)`:
   - Valida `directorioBase != null` y `rutaRelativa != null && !rutaRelativa.isBlank()` (`IllegalArgumentException`).
   - Resuelve `Path destino = directorioBase.toAbsolutePath().normalize().resolve(rutaRelativa).normalize()`.
   - Si `!destino.startsWith(directorioBase.toAbsolutePath().normalize())` (intento de path traversal como `../secreto`), lanza `SecurityException`.
   - Devuelve `destino`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class SanitizadorRutas {
    + sanitizarNombre(String) : String
    + resolverSeguro(Path, String) : Path
  }
}
```
