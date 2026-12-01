# Visitor — Árbol de expresiones aritméticas

Implementá el patrón **Visitor** en `ar.unrn` sobre un AST de expresiones aritméticas (`Numero`, `Suma`, `Multiplicacion`) con dos visitantes: evaluación numérica y formateo infijo.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Expresion {
    + <T> aceptar(VisitanteExpresion<T>) : T
  }
  interface VisitanteExpresion<T> {
    + visitarNumero(Numero) : T
    + visitarSuma(Suma) : T
    + visitarMultiplicacion(Multiplicacion) : T
  }
  class EvaluadorVisitor {
    + visitarNumero(Numero) : Integer
    + visitarSuma(Suma) : Integer
    + visitarMultiplicacion(Multiplicacion) : Integer
  }
  class FormateadorInfijoVisitor {
    + visitarNumero(Numero) : String
    + visitarSuma(Suma) : String
    + visitarMultiplicacion(Multiplicacion) : String
  }
  class Multiplicacion <<record>> {
    + <T> aceptar(VisitanteExpresion<T>) : T
  }
  class Numero <<record>> {
    + <T> aceptar(VisitanteExpresion<T>) : T
  }
  class Suma <<record>> {
    + <T> aceptar(VisitanteExpresion<T>) : T
  }
}
Expresion <|.. Multiplicacion
Expresion <|.. Numero
Expresion <|.. Suma
VisitanteExpresion <|.. EvaluadorVisitor
VisitanteExpresion <|.. FormateadorInfijoVisitor
EvaluadorVisitor ..> Multiplicacion
EvaluadorVisitor ..> Numero
EvaluadorVisitor ..> Suma
Expresion ..> VisitanteExpresion
FormateadorInfijoVisitor ..> Multiplicacion
FormateadorInfijoVisitor ..> Numero
FormateadorInfijoVisitor ..> Suma
Multiplicacion ..> VisitanteExpresion
Numero ..> VisitanteExpresion
Suma ..> VisitanteExpresion
VisitanteExpresion ..> Multiplicacion
VisitanteExpresion ..> Numero
VisitanteExpresion ..> Suma
```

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
