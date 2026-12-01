# SOLID Integral — Sistema de reservas hoteleras

Integrá SRP, OCP y DIP en `ar.unrn` para modelar un servicio de reservas hoteleras con tarifas intercambiables, persistencia desacoplada y notificación al huésped.

## Especificación

1. `Reserva` (record): `(String id, String huesped, int noches, double total)`.
2. `CalculadorTarifa` (interfaz, OCP): `double calcularTotal(int noches, double precioBaseNoche)`.
   - `TarifaEstandar`: `noches * precioBaseNoche`.
   - `TarifaEstadiaLarga(int minNoches, double descuento)`: si `noches >= minNoches` aplica `(1 - descuento)`, sino tarifa estándar.
3. `RepositorioReservas` (interfaz, DIP): `void guardar(Reserva reserva)` y `List<Reserva> listar()`.
   - `RepositorioReservasMemoria`.
4. `NotificadorReserva` (interfaz, DIP): `void notificar(Reserva reserva)`.
5. `ServicioReservas`:
   - Constructor `ServicioReservas(double precioBaseNoche, CalculadorTarifa tarifa, RepositorioReservas repo, NotificadorReserva notificador)`.
   - `Reserva crearReserva(String huesped, int noches)`: valida `huesped` no blanco y `noches >= 1`, genera ID `"RES-" + secuencia`, calcula total, guarda en repo y notifica.
