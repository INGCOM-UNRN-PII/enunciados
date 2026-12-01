# Sistema de subastas con historial de ofertas

Implementá en el paquete `ar.unrn` un sistema de subastas:

- `Oferta(String postor, double monto)` (postor no vacío, `monto > 0`).
- `SubastaException extends RuntimeException`
- `Subasta`:
  - `Subasta(String articulo, double precioBase)` (`articulo` no vacío, `precioBase > 0`).
  - `void ofertar(String postor, double monto)`:
    - Si la subasta está cerrada, lanza `SubastaException`.
    - Si es la primera oferta, debe ser `>= precioBase`; si ya hay ofertas, debe ser estrictamente mayor (`>`) a la mejor oferta actual. Si no cumple, lanza `SubastaException`.
  - `Optional<Oferta> mejorOferta()`
  - `List<Oferta> historial()`: devuelve una lista inmutable con todas las ofertas aceptadas en orden cronológico.
  - `Optional<Oferta> cerrar()`: cierra la subasta (si ya estaba cerrada lanza `SubastaException`) y devuelve la oferta ganadora.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Oferta <<record>>
  class Subasta {
    + <<create>> Subasta(String, double)
    + ofertar(String, double) : void
    + mejorOferta() : Optional<Oferta>
    + historial() : List<Oferta>
    + cerrar() : Optional<Oferta>
  }
  class SubastaException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- SubastaException
Subasta ..> Oferta
```
