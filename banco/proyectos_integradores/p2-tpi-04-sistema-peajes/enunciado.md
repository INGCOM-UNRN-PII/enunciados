# Sistema de peajes y telepeaje con tarifa por hora pico

Implementá en el paquete `ar.unrn` un sistema de telepeaje:

- `CategoriaVehiculo` (enum): `MOTO(500.0)`, `AUTO(1000.0)`, `CAMION(2500.0)` con método `public double tarifaBase()`.
- `SaldoInsuficienteException extends RuntimeException`
- `CuentaTelepeaje`:
  - `CuentaTelepeaje(String patente, CategoriaVehiculo categoria, double saldoInicial)`
  - `void recargar(double monto)` (`monto > 0`)
  - `double saldo()` y `CategoriaVehiculo categoria()` y `String patente()`
- `EstacionPeaje`:
  - `void registrarCuenta(CuentaTelepeaje cuenta)`
  - `double cobrarPase(String patente, LocalTime hora)`:
    - En hora pico (`07:00` a `10:00` inclusive y `17:00` a `20:00` inclusive) aplica un recargo del **25%** sobre la tarifa base.
    - Si el saldo de la cuenta es menor al importe, lanza `SaldoInsuficienteException` sin descontar saldo.
    - Registra el total recaudado accesible vía `double totalRecaudado()`.
