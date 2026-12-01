# Pila de capacidad fija con excepciones de desbordamiento

Implementá en el paquete `ar.unrn`:

1. `DesbordamientoPilaException` (unchecked) y `PilaVaciaException` (unchecked).
2. `PilaFija` de `int` con:
   - Constructor `public PilaFija(int capacidad)` (`capacidad <= 0` lanza `IllegalArgumentException`).
   - `public void apilar(int valor)` (si está llena, lanza `DesbordamientoPilaException`).
   - `public int desapilar()` (si está vacía, lanza `PilaVaciaException`).
   - `public int cima()` (si está vacía, lanza `PilaVaciaException`).
   - `public int tamano()`

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class PilaFija {
    + <<create>> PilaFija(int)
    + apilar(int) : void
    + desapilar() : int
    + cima() : int
    + tamano() : int
  }
  class DesbordamientoPilaException <<exception>>
  class PilaVaciaException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- DesbordamientoPilaException
RuntimeException <|-- PilaVaciaException
```
