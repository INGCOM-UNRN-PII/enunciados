# Figuras Geométricas Polimórficas

Implementá en `ar.unrn` la clase abstracta `Figura` (`double area()`, `double perimetro()`, `String nombre()`) y las subclases `Circulo`, `Rectangulo` y `TrianguloRectangulo`, junto a `CalculadoraGeometrica` (`double areaTotal(List<Figura>)` y `Figura mayorArea(List<Figura>)`).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CalculadoraGeometrica {
    + areaTotal(List<Figura>) : double
    + mayorArea(List<Figura>) : Figura
  }
  class Circulo {
    + <<create>> Circulo(double)
    + area() : double
    + perimetro() : double
    + nombre() : String
  }
  abstract class Figura {
    + {abstract} area() : double
    + {abstract} perimetro() : double
    + {abstract} nombre() : String
  }
  class Rectangulo {
    + <<create>> Rectangulo(double, double)
    + area() : double
    + perimetro() : double
    + nombre() : String
  }
  class TrianguloRectangulo {
    + <<create>> TrianguloRectangulo(double, double)
    + area() : double
    + perimetro() : double
    + nombre() : String
  }
}
Figura <|-- Circulo
Figura <|-- Rectangulo
Figura <|-- TrianguloRectangulo
CalculadoraGeometrica ..> Figura
```
