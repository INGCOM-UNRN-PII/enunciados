# Cola acotada con excepciones de estado

Implementá en el paquete `ar.unrn`:

1. `ColaLlenaException` (unchecked) y `ColaVaciaException` (unchecked).
2. `ColaAcotada<T>` con:
   - Constructor `public ColaAcotada(int capacidad)` (si `capacidad <= 0`, lanzá `IllegalArgumentException`).
   - `public void encolar(T elemento)` (si `elemento == null`, lanzá `IllegalArgumentException`; si está llena, lanzá `ColaLlenaException`).
   - `public T desencolar()` (si está vacía, lanzá `ColaVaciaException`).
   - `public int cantidad()` y `public int capacidad()`.
