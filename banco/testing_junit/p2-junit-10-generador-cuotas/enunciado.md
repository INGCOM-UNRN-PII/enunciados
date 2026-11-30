# Generador de Plan de Cuotas

Implementá `GeneradorCuotas` en `ar.unrn` trabajando en **centavos** (`long`) para evitar errores de punto flotante.

## Método
- `public static List<Long> generar(long totalCentavos, int cantidadCuotas)`:
  - `totalCentavos > 0`, `cantidadCuotas >= 1` (si no, `IllegalArgumentException`).
  - Todas las cuotas deben ser iguales a `totalCentavos / cantidadCuotas`, excepto la última cuota que absorbe el resto (`totalCentavos % cantidadCuotas`), de modo que la suma de la lista sea **exactamente** `totalCentavos`.
