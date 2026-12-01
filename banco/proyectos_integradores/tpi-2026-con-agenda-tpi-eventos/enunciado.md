# TPI 2026 - Anexo de Dominio: Gestion de Eventos

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorEventos`: administra multiples organizadoras.
- `Organizadora`: unidad operativa con sedes y calendario.
- `Evento`: item operativo con ID, fecha, capacidad y estado.
- `Asistente`: actor principal (DNI/email único).
- `EventoRegistro`: historial inmutable de inscripciónes y cambios.

Cada `Organizadora` debe incorporar una agenda reutilizada de TP9 para asistentes, proveedores y contactos clave.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorEventos <<gestor>>
class Organizadora <<unidad>>
class Evento <<ítem>>
class Asistente <<actor>>
class EventoRegistro <<evento>>
MultiGestorEventos "1" o-- "*" Organizadora : administra
Organizadora "1" *-- "*" Evento
Evento "*" --> "1" Asistente
Evento "1" *-- "*" EventoRegistro : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Organizadora *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar organizadora.
2. Crear, reprogramar y cancelar evento.
3. Registrar y remover asistentes.
4. Buscar evento por ID y asistente por identificador.
5. Listar eventos por fecha y por ocupación.
6. Registrar eventos de registro (inscripción, check-in, baja, devolución).
7. Obtener métricas por organizadora y globales.
8. Limpiar organizadora sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar evento por ID.
- No exceder capacidad maxima del evento.
- [Complejidad extra] Lista de espera con promoción automática al liberarse cupo.
- Política de reembolso según fecha de cancelación.
- Historial de registro append-only.

## Métricas mínimas

- Tasa de asistencia real por evento.
- Porcentaje de ocupación promedio.
- Recaudación neta por organizadora.

## Patrones sugeridos para este dominio

- Nivel A: `Facade` para integrar Agenda TP9 con asistentes/proveedores.
- Nivel B: `Observer` (notificaciónes), `Strategy` (pricing/reembolso), `State` (ciclo del evento).

## Validación especifica

- Tests de capacidad y lista de espera.
- Tests de reprogramación y políticas de reembolso.
- Tests de persistencia de inscripciónes y eventos de registro.
