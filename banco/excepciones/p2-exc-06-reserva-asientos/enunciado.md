# Reserva de asientos con excepciones de dominio

Implementá en el paquete `ar.unrn`:

1. `AsientoInexistenteException` (unchecked) y `AsientoOcupadoException` (checked).
2. `SalaCine` con:
   - Constructor `public SalaCine(int cantidadAsientos)` (asientos numerados de `1` a `cantidadAsientos`; si `cantidadAsientos <= 0`, lanzá `IllegalArgumentException`).
   - `public void reservar(int numeroAsiento) throws AsientoOcupadoException`
   - `public void liberar(int numeroAsiento)` (si no estaba ocupado, no hace nada; si no existe, lanza `AsientoInexistenteException`).
   - `public int disponibles()`

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class SalaCine {
    + <<create>> SalaCine(int)
    + reservar(int) : void
    + liberar(int) : void
    + disponibles() : int
  }
  class AsientoInexistenteException <<exception>>
  class AsientoOcupadoException <<exception>>
}
class Exception #f4f4f4
class RuntimeException #f4f4f4
Exception <|-- AsientoOcupadoException
RuntimeException <|-- AsientoInexistenteException
```
