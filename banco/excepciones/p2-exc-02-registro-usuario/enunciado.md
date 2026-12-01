# Validación de registro de usuario con excepción detallada

Implementá en el paquete `ar.unrn`:

1. `UsuarioInvalidoException` (checked, hereda de `Exception`) con campo `campo` (`String`) y getter `campo()`.
2. `ValidadorUsuario` con:
   - `public static void validarNombre(String nombre) throws UsuarioInvalidoException` (no `null`, no en blanco, mínimo 3 caracteres sin espacios extremos; si falla, `campo = "nombre"`).
   - `public static void validarEdad(int edad) throws UsuarioInvalidoException` (entre `18` y `120` inclusive; si falla, `campo = "edad"`).
   - `public static void validarEmail(String email) throws UsuarioInvalidoException` (no `null`, contiene `'@'` con parte previa y posterior no vacías y un `'.'` en el dominio; si falla, `campo = "email"`).
   - `public static void registrar(String nombre, int edad, String email) throws UsuarioInvalidoException` que ejecuta las tres validaciones en orden.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ValidadorUsuario {
    + {static} validarNombre(String) : void
    + {static} validarEdad(int) : void
    + {static} validarEmail(String) : void
    + {static} registrar(String, int, String) : void
  }
  class UsuarioInvalidoException <<exception>>
}
class Exception #f4f4f4
Exception <|-- UsuarioInvalidoException
```
