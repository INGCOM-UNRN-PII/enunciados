# TPI 2026 - Anexo de Dominio: Juego de Cartas Competitivo

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorTorneos`: administra multiples torneos.
- `Torneo`: unidad operativa con formato y rondas.
- `PartidaCartas`: item operativo con ID, estado y resultado.
- `JugadorCartas`: actor principal (nick único).
- `EventoRonda`: historial inmutable de jugadas y resultados.

Cada `Torneo` debe incorporar una agenda reutilizada de TP9 para jugadores y árbitros.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorTorneos <<gestor>>
class Torneo <<unidad>>
class PartidaCartas <<ítem>>
class JugadorCartas <<actor>>
class EventoRonda <<evento>>
MultiGestorTorneos "1" o-- "*" Torneo : administra
Torneo "1" *-- "*" PartidaCartas
PartidaCartas "*" --> "1" JugadorCartas
PartidaCartas "1" *-- "*" EventoRonda : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Torneo *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar torneo.
2. Registrar y remover jugadores.
3. Generar emparejamientos por ronda.
4. Registrar resultado de partida por ID.
5. Buscar partida por ID y jugador por nick.
6. Listar partidas por ronda y por estado.
7. Registrar eventos de ronda (jugada válida, penalización, victoria).
8. Obtener métricas por torneo y globales.
9. Limpiar torneo sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar jugadores por nick en torneo.
- No permitir reportar resultado dos veces para la misma partida.
- [Complejidad extra] Sistema suizo con desempates por coeficiente.
- Validar mazo según reglamento activo del torneo.
- Historial de ronda append-only.

## Métricas mínimas

- Winrate por jugador.
- Duración promedio de partida.
- Distribución de desempates por ronda.

## Patrones sugeridos para este dominio

- Nivel A: `Abstract Factory` para reglamentos y formatos de torneo.
- Nivel B: `Strategy` (emparejamiento/desempate), `Command` (jugadas auditables), `Observer` (scoreboard en vivo).

## Validación especifica

- Tests de emparejamiento sin repeticiónes inválidas.
- Tests de desempate por coeficiente.
- Tests de persistencia de rondas y resultados.
