# Try-with-resources con múltiples recursos y excepciones suprimidas

Implementá en el paquete `ar.unrn`:

1. `CanalDatos` (interfaz ya provista) que extiende `AutoCloseable`:
   - `String leer() throws IOException;`
   - `void close() throws IOException;`
2. `ResultadoLectura` (clase inmutable):
   - `public ResultadoLectura(String contenido, List<Throwable> suprimidas)` (copia defensiva de la lista; si es `null`, lanza `IllegalArgumentException`).
   - `public String contenido()`
   - `public List<Throwable> suprimidas()` (devuelve lista inmodificable).
3. `LectorDual`:
   - `public ResultadoLectura leerCombinado(Supplier<CanalDatos> proveedorA, Supplier<CanalDatos> proveedorB) throws IOException`
   - Validá que ningún `Supplier` sea `null` (`IllegalArgumentException`).
   - Abrí ambos canales en un único bloque `try (CanalDatos a = proveedorA.get(); CanalDatos b = proveedorB.get())` para que se cierren en orden inverso (`b` primero, luego `a`).
   - Si ambos `leer()` y `close()` funcionan, devolvé `ResultadoLectura` con `contenidoA + "|" + contenidoB` y lista vacía de suprimidas.
   - Si ocurre una `IOException` dentro del `try`, Java adjuntará automáticamente las excepciones lanzadas por `close()` como suprimidas (`getSuppressed()`).
   - `public int contarSuprimidasAlFallar(Supplier<CanalDatos> proveedorA, Supplier<CanalDatos> proveedorB)`: ejecuta `leerCombinado` y, si lanza `IOException`, devuelve `ex.getSuppressed().length`. Si no falla, devuelve `0`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CanalDatos {
    + leer() : String
    + close() : void
  }
  class LectorDual {
    + leerCombinado(Supplier<CanalDatos>, Supplier<CanalDatos>) : ResultadoLectura
    + contarSuprimidasAlFallar(Supplier<CanalDatos>, Supplier<CanalDatos>) : int
  }
  class ResultadoLectura {
    + <<create>> ResultadoLectura(String, List<Throwable>)
    + contenido() : String
    + suprimidas() : List<Throwable>
  }
}
interface AutoCloseable #f4f4f4
AutoCloseable <|-- CanalDatos
LectorDual ..> CanalDatos
LectorDual ..> ResultadoLectura
```
