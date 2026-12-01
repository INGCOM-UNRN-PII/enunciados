# Mediator — Torre de control aéreo

Implementá en `ar.unrn` el patrón **Mediator** para coordinar solicitudes de aterrizaje y despegue de aeronaves mediante una única torre de control, sin que las aeronaves se conozcan entre sí.

## Especificación

1. `TorreControl` (interfaz):
   - `void registrar(Aeronave aeronave)`
   - `boolean solicitarAterrizaje(Aeronave aeronave)`
   - `void liberarPista(Aeronave aeronave)`
2. `Aeronave` (clase):
   - Constructor `Aeronave(String matricula, TorreControl torre)`: se registra automáticamente en la torre.
   - `String matricula()`, `boolean enTierra()`.
   - `boolean pedirAterrizaje()`: delega en `torre.solicitarAterrizaje(this)`. Si es `true`, pasa a `enTierra = true`.
   - `void despegar()`: si está en tierra, invoca `torre.liberarPista(this)` y pasa a `enTierra = false`.
3. `TorreControlPistaUnica` (implementa `TorreControl`):
   - Mantiene la pista ocupada (`Aeronave ocupante`) y un historial de eventos `List<String> historial()`.
   - Si la pista está libre, asigna `ocupante = aeronave`, registra `"ATERRIZA:" + aeronave.matricula()` y devuelve `true`; si está ocupada devuelve `false`.
   - `liberarPista`: si `aeronave.equals(ocupante)`, libera la pista (`ocupante = null`) y registra `"DESPEGA:" + aeronave.matricula()`.
