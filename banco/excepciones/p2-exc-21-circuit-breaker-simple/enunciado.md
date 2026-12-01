# Circuit Breaker simple para llamadas falibles

Implementá en el paquete `ar.unrn`:

1. `CircuitoAbiertoException` (unchecked, hereda de `RuntimeException`).
2. `OperacionRemota<T>` (interfaz funcional ya provista): `T ejecutar() throws Exception;`.
3. `CircuitBreaker`:
   - Constructor `public CircuitBreaker(int umbralFallos)`: `umbralFallos >= 1` (sino `IllegalArgumentException`).
   - `public <T> T ejecutar(OperacionRemota<T> operacion) throws Exception`:
     - Si `operacion == null`, lanza `IllegalArgumentException`.
     - Si el circuito está abierto (`fallosConsecutivos >= umbralFallos`), lanza `CircuitoAbiertoException` SIN invocar `operacion.ejecutar()`.
     - Si tiene éxito, reinicia `fallosConsecutivos` a `0` y devuelve el resultado.
     - Si lanza una `Exception`, incrementa `fallosConsecutivos` en `1` y relanza la excepción original.
   - `public void resetear()`, `public boolean estaAbierto()`, `public int fallosConsecutivos()`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface OperacionRemota<T> {
    + ejecutar() : T
  }
  class CircuitBreaker {
    + <<create>> CircuitBreaker(int)
    + <T> ejecutar(OperacionRemota<T>) : T
    + resetear() : void
    + estaAbierto() : boolean
    + fallosConsecutivos() : int
  }
  class CircuitoAbiertoException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- CircuitoAbiertoException
CircuitBreaker ..> OperacionRemota
```
