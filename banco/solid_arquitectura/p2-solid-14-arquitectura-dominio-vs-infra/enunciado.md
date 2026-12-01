# Arquitectura — Separación Dominio vs Infraestructura en reservas de turnos

Implementá una arquitectura limpia separando el dominio (`ar.unrn.dominio`) de la infraestructura (`ar.unrn.infraestructura`). El dominio **no** puede importar `java.nio.file.*` ni `java.io.*`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn.dominio {
  interface RepositorioTurnos {
    + guardar(Turno) : void
    + existeEnHorario(LocalDateTime) : boolean
    + listarTodos() : List<Turno>
  }
  class ServicioTurnos {
    + <<create>> ServicioTurnos(RepositorioTurnos)
    + reservar(String, LocalDateTime) : Turno
  }
  class Turno <<record>>
}
package ar.unrn.infraestructura {
  class RepositorioTurnosArchivo {
    + <<create>> RepositorioTurnosArchivo(Path)
    + guardar(Turno) : void
    + existeEnHorario(LocalDateTime) : boolean
    + listarTodos() : List<Turno>
  }
  class RepositorioTurnosMemoria {
    + guardar(Turno) : void
    + existeEnHorario(LocalDateTime) : boolean
    + listarTodos() : List<Turno>
  }
}
RepositorioTurnos <|.. RepositorioTurnosArchivo
RepositorioTurnos <|.. RepositorioTurnosMemoria
RepositorioTurnos ..> Turno
RepositorioTurnosArchivo ..> Turno
RepositorioTurnosMemoria ..> Turno
ServicioTurnos ..> RepositorioTurnos
ServicioTurnos ..> Turno
```

## Estructura de paquetes

### Paquete `ar.unrn.dominio`
1. `Turno` (record): `(String paciente, LocalDateTime fechaHora)`.
   - Validación: `paciente` no blanco, `fechaHora` no nulo.
2. `RepositorioTurnos` (interfaz):
   - `void guardar(Turno turno)`
   - `boolean existeEnHorario(LocalDateTime fechaHora)`
   - `List<Turno> listarTodos()`
3. `ServicioTurnos` (clase):
   - Constructor `ServicioTurnos(RepositorioTurnos repositorio)`.
   - `Turno reservar(String paciente, LocalDateTime fechaHora)`: si ya existe un turno en ese horario, lanza `IllegalStateException`; si no, crea y guarda el turno.

### Paquete `ar.unrn.infraestructura`
4. `RepositorioTurnosMemoria` (implementa `RepositorioTurnos`): almacén en memoria.
5. `RepositorioTurnosArchivo` (implementa `RepositorioTurnos`):
   - Constructor `RepositorioTurnosArchivo(Path archivo)`: persiste cada turno como línea CSV `paciente;fechaHoraISO` en `UTF-8`, creando el archivo si no existe.
