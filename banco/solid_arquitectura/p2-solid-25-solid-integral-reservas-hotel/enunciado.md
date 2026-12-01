# SOLID Integral — Sistema de reservas hoteleras

Integrá SRP, OCP y DIP en `ar.unrn` para modelar un servicio de reservas hoteleras con tarifas intercambiables, persistencia desacoplada y notificación al huésped.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CalculadorTarifa {
    + calcularTotal(int, double) : double
  }
  interface NotificadorReserva {
    + notificar(Reserva) : void
  }
  interface RepositorioReservas {
    + guardar(Reserva) : void
    + listar() : List<Reserva>
  }
  class RepositorioReservasMemoria {
    + guardar(Reserva) : void
    + listar() : List<Reserva>
  }
  class Reserva <<record>>
  class ServicioReservas {
    + <<create>> ServicioReservas(double, CalculadorTarifa, RepositorioReservas, NotificadorReserva)
    + crearReserva(String, int) : Reserva
  }
  class TarifaEstadiaLarga {
    + <<create>> TarifaEstadiaLarga(int, double)
    + calcularTotal(int, double) : double
  }
  class TarifaEstandar {
    + calcularTotal(int, double) : double
  }
}
CalculadorTarifa <|.. TarifaEstadiaLarga
CalculadorTarifa <|.. TarifaEstandar
RepositorioReservas <|.. RepositorioReservasMemoria
NotificadorReserva ..> Reserva
RepositorioReservas ..> Reserva
RepositorioReservasMemoria ..> Reserva
ServicioReservas ..> CalculadorTarifa
ServicioReservas ..> NotificadorReserva
ServicioReservas ..> RepositorioReservas
ServicioReservas ..> Reserva
```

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
