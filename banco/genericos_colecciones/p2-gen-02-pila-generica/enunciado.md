# Pila Genérica `Pila<T>`

Implementá `PilaVaciaException` (unchecked) y `Pila<T>` en `ar.unrn`:
- `void apilar(T elemento)` (no permite `null`, `IllegalArgumentException`).
- `T desapilar()` (lanza `PilaVaciaException` si está vacía).
- `T cima()` (lanza `PilaVaciaException` si está vacía).
- `boolean estaVacia()` y `int tamanio()`.
