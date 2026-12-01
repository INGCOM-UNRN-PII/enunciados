# Visitor — Árbol de expresiones aritméticas

Implementá el patrón **Visitor** en `ar.unrn` sobre un AST de expresiones aritméticas (`Numero`, `Suma`, `Multiplicacion`) con dos visitantes: evaluación numérica y formateo infijo.

## Especificación

1. `Expresion` (interfaz): `<T> T aceptar(VisitanteExpresion<T> visitante)`.
2. `VisitanteExpresion<T>` (interfaz):
   - `T visitarNumero(Numero n)`
   - `T visitarSuma(Suma s)`
   - `T visitarMultiplicacion(Multiplicacion m)`
3. Nodos (records que implementan `Expresion`):
   - `Numero(int valor)`
   - `Suma(Expresion izquierda, Expresion derecha)`
   - `Multiplicacion(Expresion izquierda, Expresion derecha)`
4. Visitantes:
   - `EvaluadorVisitor` (`VisitanteExpresion<Integer>`): evalúa el resultado entero.
   - `FormateadorInfijoVisitor` (`VisitanteExpresion<String>`): devuelve `String.valueOf(valor)` para `Numero`, `"(" + izq + " + " + der + ")"` para `Suma` y `"(" + izq + " * " + der + ")"` para `Multiplicacion`.
