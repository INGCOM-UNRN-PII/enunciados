# Polígono Inmutable con Copia Defensiva

Implementá `Punto2D` y `Poligono` inmutables en `ar.unrn`.

## Contratos e invariantes
- `Punto2D(double x, double y)`: inmutable; `double x()`, `double y()`, `double distanciaA(Punto2D otro)`, `Punto2D trasladar(double dx, double dy)`, `equals`, `hashCode`.
- `Poligono(List<Punto2D> vertices)`:
  - `vertices != null`, al menos `3` vértices, y ningún elemento `null` (`IllegalArgumentException`).
  - Debe realizar **copia defensiva** de la lista recibida para que mutaciones externas no alteren al polígono.
- `List<Punto2D> vertices()`: retorna una lista inmutable (o copia defensiva).
- `int cantidadVertices()`.
- `double perimetro()`: suma de las distancias entre vértices consecutivos cerrando del último al primero.
- `Poligono trasladar(double dx, double dy)`: retorna un nuevo `Poligono` con todos los vértices trasladados.
- Implementá `equals` y `hashCode`.
