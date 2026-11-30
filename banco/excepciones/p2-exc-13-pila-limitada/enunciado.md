# Pila de capacidad fija con excepciones de desbordamiento

Implementá en el paquete `ar.unrn`:

1. `DesbordamientoPilaException` (unchecked) y `PilaVaciaException` (unchecked).
2. `PilaFija` de `int` con:
   - Constructor `public PilaFija(int capacidad)` (`capacidad <= 0` lanza `IllegalArgumentException`).
   - `public void apilar(int valor)` (si está llena, lanza `DesbordamientoPilaException`).
   - `public int desapilar()` (si está vacía, lanza `PilaVaciaException`).
   - `public int cima()` (si está vacía, lanza `PilaVaciaException`).
   - `public int tamano()`
