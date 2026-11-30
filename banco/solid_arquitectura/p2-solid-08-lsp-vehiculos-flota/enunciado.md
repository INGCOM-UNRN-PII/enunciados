# LSP — Vehículos de flota y capacidades sin sorpresas

En una flota logística conviven vehículos a combustión y eléctricos. Si todos heredaran `cargarNafta()`, los eléctricos romperían LSP. Diseñá la jerarquía correcta en `ar.unrn`.

## Especificación

1. `Transporte` (interfaz):
   - `String patente()`
   - `double autonomiaKm()`
   - `double costoViaje(double km)`: costo estimado de recorrer `km` (`km >= 0`). Si `km > autonomiaKm()`, lanza `IllegalStateException`.

2. `VehiculoCombustion` (clase, implementa `Transporte`):
   - `VehiculoCombustion(String patente, double litrosEnTanque, double consumoLitrosPorKm, double precioLitro)`
   - `autonomiaKm()`: `litrosEnTanque / consumoLitrosPorKm`.
   - `costoViaje(double km)`: `km * consumoLitrosPorKm * precioLitro`.
   - `void cargarCombustible(double litros)`.

3. `VehiculoElectrico` (clase, implementa `Transporte`):
   - `VehiculoElectrico(String patente, double kwhDisponibles, double consumoKwhPorKm, double precioKwh)`
   - `autonomiaKm()`: `kwhDisponibles / consumoKwhPorKm`.
   - `costoViaje(double km)`: `km * consumoKwhPorKm * precioKwh`.
   - `void recargarBateria(double kwh)`.

4. `PlanificadorFlota` (clase):
   - `Optional<Transporte> elegirMasEconomico(List<Transporte> flota, double km)`: devuelve el transporte con autonomía suficiente (`>= km`) y menor `costoViaje(km)`.
