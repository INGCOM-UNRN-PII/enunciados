# Impresora

Implementá la clase `Impresora` en `ar.unrn` que controle hojas disponibles, nivel de tinta (`0..100`) y estado de atasco.

## Requisitos
- Constructor `Impresora(int capacidadHojas)`: `capacidadHojas > 0` (`IllegalArgumentException`). Inicia con `0` hojas, `100` de tinta y sin atasco.
- `void cargarHojas(int cantidad)`: `cantidad > 0` (`IllegalArgumentException`). Si supera `capacidadHojas`, se carga hasta el tope `capacidadHojas`.
- `void recargarTinta(int porcentaje)`: `porcentaje > 0` (`IllegalArgumentException`). Se suma hasta un máximo de `100`.
- `void imprimir(int paginas)`:
  - `paginas > 0` (`IllegalArgumentException`).
  - Si está atascada, lanzá `IllegalStateException`.
  - Cada página consume `1` hoja y `1` unidad de tinta. Si falta papel o tinta, lanzá `IllegalStateException` sin modificar el estado.
- `void simularAtasco()` y `void desatascar()`.
- `boolean estaAtascada()`, `int hojasDisponibles()`, `int nivelTinta()`, `int totalPaginasImpresas()`.
