# Tipos de Habitación Hotelera

Implementá la jerarquía abstracta `Habitacion` en `ar.unrn` con cálculo polimórfico de tarifas.

## Requisitos
- Clase abstracta `Habitacion(int numero, long precioBaseNocheCentavos, int capacidadMaxima)`:
  - `numero > 0`, `precioBaseNocheCentavos > 0`, `capacidadMaxima > 0` (`IllegalArgumentException`).
  - `public final long calcularTarifaCentavos(int noches, int huespedes)`:
    - Valida `noches >= 1` y `huespedes >= 1` (`IllegalArgumentException`).
    - Si `huespedes > capacidadMaxima`, lanzá `IllegalStateException`.
    - Delega en `protected abstract long tarifaNeta(int noches, int huespedes)`.
- Subclases:
  - `HabitacionEstandar(int numero, long precioBaseNocheCentavos)` (capacidad `2`): `noches * precioBaseNocheCentavos`.
  - `Suite(int numero, long precioBaseNocheCentavos, long cargoServicioPorNocheCentavos)` (capacidad `4`, `cargoServicio >= 0`): `noches * (precioBaseNocheCentavos + cargoServicioPorNocheCentavos)`.
  - `CabaniaFamiliar(int numero, long precioBaseNocheCentavos, int capacidadMaxima)`: si `noches >= 5`, aplica `15%` de descuento sobre el total (`total - (total * 15) / 100`).
