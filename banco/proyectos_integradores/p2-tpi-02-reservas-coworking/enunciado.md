# Sistema de reservas de salas de co-working

Implementá en el paquete `ar.unrn` un sistema de reservas de salas:

- `Sala(String codigo, int capacidad, double tarifaHora)`
- `Reserva(String id, String codigoSala, String cliente, LocalDateTime inicio, LocalDateTime fin, double montoTotal)`
- `SolapamientoException extends RuntimeException`
- `GestorCoworking`:
  - `void registrarSala(Sala sala)`
  - `Reserva reservar(String id, String codigoSala, String cliente, LocalDateTime inicio, LocalDateTime fin)`:
    - Valida que `inicio` sea anterior a `fin`, que la duración sea en horas exactas (>= 1 hora) y que no se solape con otra reserva activa de la misma sala (si se solapa, lanza `SolapamientoException`).
    - Calcula `montoTotal = horas * tarifaHora`.
  - `double cancelar(String idReserva, LocalDateTime momentoCancelacion)`:
    - Si faltan al menos 24 horas para el `inicio` de la reserva, devuelve el 100% del `montoTotal`; si faltan menos de 24 horas, devuelve el 50%. Libera la sala.
  - `List<Reserva> reservasDeSala(String codigoSala)` ordenadas cronológicamente por `inicio`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class GestorCoworking {
    + registrarSala(Sala) : void
    + reservar(String, String, String, LocalDateTime, LocalDateTime) : Reserva
    + cancelar(String, LocalDateTime) : double
    + reservasDeSala(String) : List<Reserva>
  }
  class Reserva <<record>>
  class Sala <<record>>
  class SolapamientoException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- SolapamientoException
GestorCoworking ..> Reserva
GestorCoworking ..> Sala
```
