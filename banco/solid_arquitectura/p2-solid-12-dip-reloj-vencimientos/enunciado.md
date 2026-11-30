# DIP — Abstracción de reloj del sistema para cuotas y vencimientos

Llamar directamente a `LocalDate.now()` dentro de la lógica de negocio acopla el dominio al reloj del sistema y vuelve frágiles los tests. Invertí esa dependencia en `ar.unrn`.

## Especificación

1. `Reloj` (interfaz):
   - `LocalDate hoy()`

2. `RelojFijo` (implementa `Reloj`):
   - `RelojFijo(LocalDate fechaInicial)`
   - `void avanzarDias(int dias)` (`dias >= 0`)
   - `LocalDate hoy()`

3. `Cuota` (clase):
   - `Cuota(String id, double monto, LocalDate fechaVencimiento)`
   - Getters: `id()`, `monto()`, `fechaVencimiento()`.

4. `GestorVencimientos` (clase):
   - Constructor `GestorVencimientos(Reloj reloj)`.
   - `boolean estaVencida(Cuota cuota)`: `true` si `reloj.hoy().isAfter(cuota.fechaVencimiento())`.
   - `double calcularMontoConRecargo(Cuota cuota, double tasaDiaria)`: si no está vencida devuelve `cuota.monto()`; si está vencida, suma `cuota.monto() * tasaDiaria * diasDeAtraso` (usando `ChronoUnit.DAYS.between`).
   - `List<Cuota> filtrarVencidas(List<Cuota> cuotas)`.
