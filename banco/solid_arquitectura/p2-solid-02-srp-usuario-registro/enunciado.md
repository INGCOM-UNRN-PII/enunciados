# SRP — Validación, hash y notificación en registro de usuarios

Diseñá un flujo de registro de usuarios en `ar.unrn` separando las responsabilidades de validación, codificación de contraseña, persistencia y notificación.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CodificadorPassword {
    + codificar(String) : String
  }
  interface NotificadorBienvenida {
    + enviarBienvenida(Usuario) : void
  }
  interface RepositorioUsuarios {
    + existeEmail(String) : boolean
    + guardar(Usuario) : void
    + buscarPorEmail(String) : Optional<Usuario>
  }
  class CodificadorSha256 {
    + codificar(String) : String
  }
  class ServicioRegistro {
    + <<create>> ServicioRegistro(ValidadorUsuario, CodificadorPassword, RepositorioUsuarios, NotificadorBienvenida)
    + registrar(String, String, String) : Usuario
  }
  class Usuario {
    + <<create>> Usuario(String, String, String)
    + email() : String
    + passwordHash() : String
    + nombre() : String
  }
  class ValidadorUsuario {
    + validar(String, String, String) : void
  }
}
CodificadorPassword <|.. CodificadorSha256
NotificadorBienvenida ..> Usuario
RepositorioUsuarios ..> Usuario
ServicioRegistro ..> CodificadorPassword
ServicioRegistro ..> NotificadorBienvenida
ServicioRegistro ..> RepositorioUsuarios
ServicioRegistro ..> Usuario
ServicioRegistro ..> ValidadorUsuario
```

## Componentes requeridos

1. `Usuario` (clase):
   - `Usuario(String email, String passwordHash, String nombre)`
   - Getters: `email()`, `passwordHash()`, `nombre()`.

2. `ValidadorUsuario` (clase):
   - `void validar(String email, String passwordPlana, String nombre)`:
     - `email` debe contener `@` y `.` después de `@`, sin espacios (`IllegalArgumentException`).
     - `passwordPlana` debe tener al menos 8 caracteres (`IllegalArgumentException`).
     - `nombre` no puede ser nulo ni estar en blanco (`IllegalArgumentException`).

3. `CodificadorPassword` (interfaz) y `CodificadorSha256` (implementación usando `java.security.MessageDigest` en hexadecimal minúscula):
   - `String codificar(String passwordPlana)`.

4. `NotificadorBienvenida` (interfaz):
   - `void enviarBienvenida(Usuario usuario)`.

5. `RepositorioUsuarios` (interfaz):
   - `boolean existeEmail(String email)`
   - `void guardar(Usuario usuario)`
   - `Optional<Usuario> buscarPorEmail(String email)`

6. `ServicioRegistro` (clase):
   - Constructor `ServicioRegistro(ValidadorUsuario validador, CodificadorPassword codificador, RepositorioUsuarios repositorio, NotificadorBienvenida notificador)`.
   - `Usuario registrar(String email, String passwordPlana, String nombre)`:
     - Valida los datos.
     - Si el email ya existe (case-insensitive o normalizado a minúsculas), lanza `IllegalStateException`.
     - Codifica la contraseña, crea el `Usuario` con el email normalizado (`trim().toLowerCase()`), lo guarda y envía la bienvenida.
