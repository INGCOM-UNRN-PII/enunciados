# Gestor de socios con repositorio en memoria y tests @Nested

Implementá en el paquete `ar.unrn`:

1. `Socio` (inmutable): `String dni()`, `String nombre()`, `boolean activo()`.
2. `RepositorioSocios` (interfaz ya provista):
   - `Optional<Socio> buscarPorDni(String dni);`
   - `void guardar(Socio socio);`
3. `GestorSocios`:
   - Constructor `public GestorSocios(RepositorioSocios repo)` (`repo == null` -> `IllegalArgumentException`).
   - `public Socio registrar(String dni, String nombre)`:
     - Valida `dni` y `nombre` no vacíos (`IllegalArgumentException`).
     - Si ya existe un socio con ese `dni`, lanza `IllegalStateException`.
     - Crea `Socio(dni, nombre, true)`, lo guarda y lo devuelve.
   - `public void darDeBaja(String dni)`:
     - Busca por `dni`; si no existe, lanza `NoSuchElementException`.
     - Si ya estaba inactivo (`!activo`), lanza `IllegalStateException`.
     - Guarda una nueva instancia con `activo = false`.
   - `public boolean estaActivo(String dni)`: devuelve `true` solo si existe y está activo.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface RepositorioSocios {
    + buscarPorDni(String) : Optional<Socio>
    + guardar(Socio) : void
  }
  class GestorSocios {
    + <<create>> GestorSocios(RepositorioSocios)
    + registrar(String, String) : Socio
    + darDeBaja(String) : void
    + estaActivo(String) : boolean
  }
  class Socio {
    + <<create>> Socio(String, String, boolean)
    + dni() : String
    + nombre() : String
    + activo() : boolean
  }
}
GestorSocios ..> RepositorioSocios
GestorSocios ..> Socio
RepositorioSocios ..> Socio
```
