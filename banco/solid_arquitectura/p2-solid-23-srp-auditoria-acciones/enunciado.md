# SRP — Módulo de auditoría de acciones de usuario

Implementá en `ar.unrn` un sistema de auditoría separando el almacenamiento de eventos de su consulta/filtrado.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface RepositorioAuditoria {
    + guardar(EventoAuditoria) : void
    + todos() : List<EventoAuditoria>
  }
  class BuscadorAuditoria {
    + <<create>> BuscadorAuditoria(RepositorioAuditoria)
    + porUsuario(String) : List<EventoAuditoria>
    + porRangoTiempo(long, long) : List<EventoAuditoria>
  }
  class EventoAuditoria <<record>>
  class RegistradorAuditoria {
    + <<create>> RegistradorAuditoria(RepositorioAuditoria)
    + registrar(String, String, String, long) : void
  }
  class RepositorioAuditoriaMemoria {
    + guardar(EventoAuditoria) : void
    + todos() : List<EventoAuditoria>
  }
}
RepositorioAuditoria <|.. RepositorioAuditoriaMemoria
BuscadorAuditoria ..> EventoAuditoria
BuscadorAuditoria ..> RepositorioAuditoria
RegistradorAuditoria ..> RepositorioAuditoria
RepositorioAuditoria ..> EventoAuditoria
RepositorioAuditoriaMemoria ..> EventoAuditoria
```

## Especificación

1. `EventoAuditoria` (record): `(String usuario, String accion, String recurso, long timestampEpoch)`.
   - Valida `usuario`, `accion`, `recurso` no nulos ni en blanco.
2. `RepositorioAuditoria` (interfaz):
   - `void guardar(EventoAuditoria evento)`
   - `List<EventoAuditoria> todos()`
3. `RepositorioAuditoriaMemoria` (implementa `RepositorioAuditoria`).
4. `BuscadorAuditoria`:
   - Constructor `BuscadorAuditoria(RepositorioAuditoria repositorio)`.
   - `List<EventoAuditoria> porUsuario(String usuario)`.
   - `List<EventoAuditoria> porRangoTiempo(long desdeInclusive, long hastaInclusive)`.
5. `RegistradorAuditoria`:
   - Constructor `RegistradorAuditoria(RepositorioAuditoria repositorio)`.
   - `void registrar(String usuario, String accion, String recurso, long timestampEpoch)`.
