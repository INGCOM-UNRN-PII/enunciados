# Reserva de asientos con excepciones de dominio

Implementá en el paquete `ar.unrn`:

1. `AsientoInexistenteException` (unchecked) y `AsientoOcupadoException` (checked).
2. `SalaCine` con:
   - Constructor `public SalaCine(int cantidadAsientos)` (asientos numerados de `1` a `cantidadAsientos`; si `cantidadAsientos <= 0`, lanzá `IllegalArgumentException`).
   - `public void reservar(int numeroAsiento) throws AsientoOcupadoException`
   - `public void liberar(int numeroAsiento)` (si no estaba ocupado, no hace nada; si no existe, lanza `AsientoInexistenteException`).
   - `public int disponibles()`
