# Validador de contraseñas con tests parametrizados

Implementá `ValidadorPassword` en `ar.unrn`:

- `public boolean esSegura(String password)`:
  - Devuelve `false` si `password == null`.
  - Debe tener longitud `>= 8`.
  - No debe contener espacios en blanco (`Character.isWhitespace`).
  - Debe contener al menos: 1 letra mayúscula, 1 letra minúscula, 1 dígito y 1 carácter especial (no letra ni dígito).
- Verificá con `@ParameterizedTest` (`@ValueSource` y `@NullSource` / `@CsvSource`) contraseñas válidas e inválidas por cada regla.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ValidadorPassword {
    + esSegura(String) : boolean
  }
}
```
