# SRP — Módulo de auditoría de acciones de usuario

Implementá en `ar.unrn` un sistema de auditoría separando el almacenamiento de eventos de su consulta/filtrado.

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
