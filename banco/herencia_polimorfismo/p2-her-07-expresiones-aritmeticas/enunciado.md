# Expresiones Aritméticas Polimórficas

Implementá la interfaz `Expresion` (`double evaluar();`, `String infija();`) en `ar.unrn` con:
- `Literal(double valor)` -> `infija()` devuelve `String.valueOf(valor)` (o entero si no tiene decimales, ej. `Double.toString(valor)`). Usemos `Double.toString(valor)` para simplicidad y claridad.
- `Suma(Expresion izq, Expresion der)` -> `"(" + izq.infija() + " + " + der.infija() + ")"`
- `Resta(Expresion izq, Expresion der)` -> `"(" + izq.infija() + " - " + der.infija() + ")"`
- `Multiplicacion(Expresion izq, Expresion der)` -> `"(" + izq.infija() + " * " + der.infija() + ")"`
- `Division(Expresion izq, Expresion der)` -> si `der.evaluar() == 0.0`, lanzá `ArithmeticException`.
