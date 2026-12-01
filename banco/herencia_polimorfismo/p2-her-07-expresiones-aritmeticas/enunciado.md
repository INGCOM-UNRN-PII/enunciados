# Expresiones Aritméticas Polimórficas

Implementá la interfaz `Expresion` (`double evaluar();`, `String infija();`) en `ar.unrn` con:
- `Literal(double valor)` -> `infija()` devuelve `String.valueOf(valor)` (o entero si no tiene decimales, ej. `Double.toString(valor)`). Usemos `Double.toString(valor)` para simplicidad y claridad.
- `Suma(Expresion izq, Expresion der)` -> `"(" + izq.infija() + " + " + der.infija() + ")"`
- `Resta(Expresion izq, Expresion der)` -> `"(" + izq.infija() + " - " + der.infija() + ")"`
- `Multiplicacion(Expresion izq, Expresion der)` -> `"(" + izq.infija() + " * " + der.infija() + ")"`
- `Division(Expresion izq, Expresion der)` -> si `der.evaluar() == 0.0`, lanzá `ArithmeticException`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Expresion {
    + evaluar() : double
    + infija() : String
  }
  class Division {
    + <<create>> Division(Expresion, Expresion)
    + evaluar() : double
    + infija() : String
  }
  class Literal {
    + <<create>> Literal(double)
    + evaluar() : double
    + infija() : String
  }
  class Multiplicacion {
    + <<create>> Multiplicacion(Expresion, Expresion)
    + evaluar() : double
    + infija() : String
  }
  class Resta {
    + <<create>> Resta(Expresion, Expresion)
    + evaluar() : double
    + infija() : String
  }
  class Suma {
    + <<create>> Suma(Expresion, Expresion)
    + evaluar() : double
    + infija() : String
  }
}
Expresion <|.. Division
Expresion <|.. Literal
Expresion <|.. Multiplicacion
Expresion <|.. Resta
Expresion <|.. Suma
```
