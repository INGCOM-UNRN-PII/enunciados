# Traducción de excepciones entre capas

Implementá en el paquete `ar.unrn`:

1. `RepositorioDatos` (interfaz ya provista): `String obtenerDato(String id) throws IOException;`.
2. `AccesoDatosException` (unchecked, hereda de `RuntimeException`) con constructor `(String mensaje, Throwable causa)`.
3. `ServicioUsuarios` con:
   - Constructor `public ServicioUsuarios(RepositorioDatos repositorio)` (`repositorio == null` -> `IllegalArgumentException`).
   - `public int leerEdad(String id)`: llama a `repositorio.obtenerDato(id)`. Si `obtenerDato` lanza `IOException`, o si el dato devuelto no es un entero válido (`NumberFormatException`), debe capturarla y lanzar `AccesoDatosException` preservando la causa original (`getCause()`). Si el dato es nulo o la edad resultante es `< 0`, lanzá `AccesoDatosException` sin necesidad de causa.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface RepositorioDatos {
    + obtenerDato(String) : String
  }
  class ServicioUsuarios {
    + <<create>> ServicioUsuarios(RepositorioDatos)
    + leerEdad(String) : int
  }
  class AccesoDatosException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- AccesoDatosException
ServicioUsuarios ..> RepositorioDatos
```
