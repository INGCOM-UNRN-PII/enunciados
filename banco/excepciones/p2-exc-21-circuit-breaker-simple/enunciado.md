# Circuit Breaker simple para llamadas falibles

Implementá en el paquete `ar.unrn`:

1. `CircuitoAbiertoException` (unchecked, hereda de `RuntimeException`).
2. `OperacionRemota<T>` (interfaz funcional ya provista): `T ejecutar() throws Exception;`.
3. `CircuitBreaker`:
   - Constructor `public CircuitBreaker(int umbralFallos)`: `umbralFallos >= 1` (sino `IllegalArgumentException`).
   - `public <T> T ejecutar(OperacionRemota<T> operacion) throws Exception`:
     - Si `operacion == null`, lanza `IllegalArgumentException`.
     - Si el circuito está abierto (`fallosConsecutivos >= umbralFallos`), lanza `CircuitoAbiertoException` SIN invocar `operacion.ejecutar()`.
     - Si tiene éxito, reinicia `fallosConsecutivos` a `0` y devuelve el resultado.
     - Si lanza una `Exception`, incrementa `fallosConsecutivos` en `1` y relanza la excepción original.
   - `public void resetear()`, `public boolean estaAbierto()`, `public int fallosConsecutivos()`.
