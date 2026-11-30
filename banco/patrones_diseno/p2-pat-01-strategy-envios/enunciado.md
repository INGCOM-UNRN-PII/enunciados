# Strategy — Cálculo dinámico de tarifas de envío

Implementá el patrón **Strategy** en `ar.unrn` para calcular el costo de envío de un paquete pudiendo cambiar la estrategia en tiempo de ejecución.

## Especificación

1. `Paquete` (record): `(double pesoKg, double distanciaKm, double valorDeclarado)`.
   - Validación: `pesoKg > 0`, `distanciaKm >= 0`, `valorDeclarado >= 0`.
2. `EstrategiaEnvio` (interfaz):
   - `double calcularCosto(Paquete paquete)`
3. Estrategias concretas:
   - `EnvioEstandar`: `100.0 + pesoKg * 20.0 + distanciaKm * 2.0`.
   - `EnvioExpres`: `250.0 + pesoKg * 35.0 + distanciaKm * 4.5`.
   - `EnvioGratisPorMonto(double montoMinimo, EstrategiaEnvio respaldo)`: si `valorDeclarado >= montoMinimo` devuelve `0.0`; caso contrario delega en `respaldo.calcularCosto(paquete)`.
4. `CalculadoraEnvio` (contexto):
   - Constructor `CalculadoraEnvio(EstrategiaEnvio estrategiaInicial)`.
   - `void cambiarEstrategia(EstrategiaEnvio nueva)`.
   - `double calcular(Paquete paquete)`.
