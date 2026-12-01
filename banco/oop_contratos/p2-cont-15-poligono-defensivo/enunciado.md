# Polígono Inmutable con Copia Defensiva

Implementá `Punto2D` y `Poligono` inmutables en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class Poligono {
    + <<create>> Poligono(List<Punto2D>)
    + vertices() : List<Punto2D>
    + cantidadVertices() : int
    + perimetro() : double
    + trasladar(double, double) : Poligono
  }
  class Punto2D {
    + <<create>> Punto2D(double, double)
    + x() : double
    + y() : double
    + distanciaA(Punto2D) : double
    + trasladar(double, double) : Punto2D
  }
}
Poligono ..> Punto2D
```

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
