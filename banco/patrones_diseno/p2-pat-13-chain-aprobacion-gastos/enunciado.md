# Chain of Responsibility — Cadena de aprobación de gastos por monto

Implementá el patrón **Chain of Responsibility** en `ar.unrn` para aprobar solicitudes de gastos según el nivel jerárquico autorizado.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  abstract class AprobadorGasto {
    + establecerSiguiente(AprobadorGasto) : AprobadorGasto
    + procesar(SolicitudGasto) : String
  }
  class Director
  class Gerente
  class SolicitudGasto <<record>>
  class Supervisor
}
AprobadorGasto <|-- Director
AprobadorGasto <|-- Gerente
AprobadorGasto <|-- Supervisor
AprobadorGasto ..> SolicitudGasto
```

## Especificación

1. `SolicitudGasto` (record): `(String concepto, double monto)`.
   - Validación: `concepto` no blanco, `monto > 0`.
2. `AprobadorGasto` (clase abstracta):
   - `AprobadorGasto establecerSiguiente(AprobadorGasto siguiente)`: guarda el siguiente y lo devuelve (para encadenar fluido).
   - `String procesar(SolicitudGasto solicitud)`: si `puedeAprobar(solicitud)` aprueba con `nombreRol()`; si no, delega al `siguiente`; si no hay siguiente, devuelve `"RECHAZADO: excede límites de aprobación"`.
   - `protected abstract boolean puedeAprobar(SolicitudGasto s);`
   - `protected abstract String nombreRol();`
3. Manejadores concretos:
   - `Supervisor`: aprueba montos `<= 1000.0` (`"Aprobado por Supervisor"`).
   - `Gerente`: aprueba montos `<= 5000.0` (`"Aprobado por Gerente"`).
   - `Director`: aprueba montos `<= 20000.0` (`"Aprobado por Director"`).
