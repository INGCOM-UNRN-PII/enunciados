# Evaluador de expresiones en notación postfija (RPN)

Implementá en el paquete `ar.unrn` la clase `EvaluadorPostfijo` con el método:

- `public int evaluar(String expresion)`

La expresión contiene enteros y operadores binarios (`+`, `-`, `*`, `/`) separados por uno o más espacios.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class EvaluadorPostfijo {
    + evaluar(String) : int
  }
}
```

## Reglas

- División entera estándar de Java (`a / b`). Si el divisor es `0`, lanzar `ArithmeticException` (o `IllegalArgumentException`, en este ejercicio lanzar `IllegalArgumentException` con mensaje descriptivo).
- Si `expresion` es nula o vacía (`isBlank()`), o faltan operandos, o sobran operandos al finalizar, o hay un token desconocido, lanzar `IllegalArgumentException`.
- Ejemplo: `"3 4 + 2 *"` -> `14`. `"10 2 - 3 +"` -> `11`.
