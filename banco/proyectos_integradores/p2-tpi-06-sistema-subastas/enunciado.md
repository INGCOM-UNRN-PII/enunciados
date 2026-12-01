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
