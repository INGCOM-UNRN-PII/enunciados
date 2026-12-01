# Servicio de Autenticación con Bloqueo Temporal

Implementá `ServicioAutenticacion` en `ar.unrn` usando las interfaces `RepositorioUsuarios` y `Reloj` (para controlar el tiempo sin `Thread.sleep`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Reloj {
    + ahora() : Instant
  }
  interface RepositorioUsuarios {
    + claveDe(String) : Optional<String>
  }
  class ServicioAutenticacion {
    + <<create>> ServicioAutenticacion(RepositorioUsuarios, Reloj)
    + autenticar(String, String) : boolean
  }
  class UsuarioBloqueadoException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- UsuarioBloqueadoException
ServicioAutenticacion ..> Reloj
ServicioAutenticacion ..> RepositorioUsuarios
```

## Reglas
- `RepositorioUsuarios`: `Optional<String> claveDe(String usuario);`
- `Reloj`: `Instant ahora();`
- `ServicioAutenticacion(RepositorioUsuarios repo, Reloj reloj)`:
  - `boolean autenticar(String usuario, String clave)`:
    - Si el usuario está bloqueado (`reloj.ahora().isBefore(bloqueadoHasta)`), lanzá `UsuarioBloqueadoException`.
    - Si las credenciales coinciden, reiniciá los intentos fallidos de ese usuario y devolvé `true`.
    - Si el usuario no existe o la clave no coincide, incrementá sus intentos fallidos y devolvé `false`. Al llegar al 3er intento fallido consecutivo, bloquealo por 15 minutos desde `reloj.ahora()`.
