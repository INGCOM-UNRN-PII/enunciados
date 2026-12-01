# Objeto Valor Inmutable `Email`

Implementá la clase inmutable `Email` en `ar.unrn` que valide y normalice direcciones de correo electrónico.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Email {
    + {static} de(String) : Email
    + valor() : String
    + usuario() : String
    + dominio() : String
  }
}
```

## Contratos e invariantes
- `Email.de(String raw)`:
  - No nulo ni en blanco (`IllegalArgumentException`).
  - Se normaliza con `trim().toLowerCase()`.
  - No debe contener espacios internos.
  - Debe contener exactamente un `@`.
  - La parte local (antes de `@`) no debe estar vacía.
  - El dominio (después de `@`) no debe estar vacío, debe contener al menos un `.`, y no puede empezar ni terminar con `.`.
- `String valor()`, `String usuario()`, `String dominio()`.
- Implementá `equals`, `hashCode` y `toString()` (retorna `valor()`).
