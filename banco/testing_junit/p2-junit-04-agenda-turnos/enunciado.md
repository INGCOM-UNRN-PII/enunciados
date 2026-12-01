# Agenda de Turnos con Doble de Prueba `Reloj`

Implementá en `ar.unrn` la interfaz `Reloj`, el record `Turno` y la clase `AgendaTurnos` para que sea 100% testeable de forma determinística sin depender del reloj del sistema.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Reloj {
    + ahora() : LocalDateTime
  }
  class AgendaTurnos {
    + <<create>> AgendaTurnos(Reloj)
    + agendar(Turno) : void
    + turnosDelDia(LocalDate) : List<Turno>
  }
  class Turno <<record>> {
    + fin() : LocalDateTime
    + seSolapaCon(Turno) : boolean
  }
}
AgendaTurnos ..> Reloj
AgendaTurnos ..> Turno
```

## Especificación
- `Reloj`: `LocalDateTime ahora();`
- `Turno(String paciente, LocalDateTime inicio, int duracionMinutos)`:
  - Precondiciones: `paciente` no nulo/vacío, `inicio` no nulo, `duracionMinutos > 0`.
- `AgendaTurnos(Reloj reloj)`:
  - `void agendar(Turno turno)`:
    - Si `turno == null`, lanzá `IllegalArgumentException`.
    - Si `turno.inicio().isBefore(reloj.ahora())`, lanzá `IllegalStateException` ("No se puede agendar en el pasado").
    - Si se solapa con algún turno existente (considerando intervalo `[inicio, inicio + duracion)`), lanzá `IllegalStateException` ("Turno solapado").
  - `List<Turno> turnosDelDia(LocalDate fecha)`: devuelve los turnos ordenados por hora de inicio.
