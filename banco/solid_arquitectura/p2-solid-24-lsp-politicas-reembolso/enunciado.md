# LSP — Políticas de reembolso con postcondición garantizada

Diseñá en `ar.unrn` una jerarquía de políticas de reembolso que cumpla estrictamente con LSP: para todo `montoOriginal >= 0`, el método `calcularReembolso(double montoOriginal)` debe devolver un valor en `[0, montoOriginal]`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface PoliticaReembolso {
    + calcularReembolso(double) : double
  }
  class ProcesadorDevoluciones {
    + procesar(PoliticaReembolso, double) : double
  }
  class ReembolsoConTope {
    + <<create>> ReembolsoConTope(double)
    + calcularReembolso(double) : double
  }
  class ReembolsoPorcentual {
    + <<create>> ReembolsoPorcentual(double)
    + calcularReembolso(double) : double
  }
  class ReembolsoTotal {
    + calcularReembolso(double) : double
  }
}
PoliticaReembolso <|.. ReembolsoConTope
PoliticaReembolso <|.. ReembolsoPorcentual
PoliticaReembolso <|.. ReembolsoTotal
ProcesadorDevoluciones ..> PoliticaReembolso
```

## Especificación

1. `PoliticaReembolso` (interfaz):
   - `double calcularReembolso(double montoOriginal)` (lanza `IllegalArgumentException` si `montoOriginal < 0`).
2. `ReembolsoTotal` (implementa `PoliticaReembolso`): devuelve `montoOriginal`.
3. `ReembolsoPorcentual` (implementa `PoliticaReembolso`):
   - Constructor `ReembolsoPorcentual(double porcentaje)` con `0.0 <= porcentaje <= 1.0`.
   - Devuelve `montoOriginal * porcentaje`.
4. `ReembolsoConTope` (implementa `PoliticaReembolso`):
   - Constructor `ReembolsoConTope(double topeMaximo)` con `topeMaximo >= 0`.
   - Devuelve `Math.min(montoOriginal, topeMaximo)`.
5. `ProcesadorDevoluciones`:
   - `double procesar(PoliticaReembolso politica, double montoOriginal)`: valida que el resultado cumpla `0 <= r <= montoOriginal` y lo devuelve.
