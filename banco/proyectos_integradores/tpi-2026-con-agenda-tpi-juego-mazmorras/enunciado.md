# TPI 2026 - Anexo de Dominio: Juego de Mazmorras

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorPartidas`: administra multiples campañas.
- `Campania`: unidad operativa con mapa, reglas y dificultad.
- `Partida`: item operativo con ID, estado y progreso.
- `Jugador`: actor principal (nick único).
- `EventoPartida`: historial inmutable de combates, loot y decisiónes.

Cada `Campania` debe incorporar una agenda reutilizada de TP9 para jugadores y contactos del clan/equipo.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorPartidas <<gestor>>
class Campania <<unidad>>
class Partida <<ítem>>
class Jugador <<actor>>
class EventoPartida <<evento>>
MultiGestorPartidas "1" o-- "*" Campania : administra
Campania "1" *-- "*" Partida
Partida "*" --> "1" Jugador
Partida "1" *-- "*" EventoPartida : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Campania *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar campaña.
2. Crear, pausar, reanudar y finalizar partida.
3. Registrar y remover jugador en partida.
4. Buscar partida por ID y jugador por nick.
5. Listar partidas por progreso y por dificultad.
6. Registrar eventos de partida (combate, daño, recompensa, muerte, respawn).
7. Obtener métricas por campaña y globales.
8. Limpiar campaña sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar partida por ID.
- No permitir acciónes de combate si la partida está finalizada.
- [Complejidad extra] Inventario con límite de peso y crafting por receta.
- Resolución de combate determinística a igual semilla.
- Historial de partida append-only.

## Métricas mínimas

- Tasa de victorias por nivel.
- Daño promedio por clase de personaje.
- Tiempo promedio de finalización por campaña.

## Patrones sugeridos para este dominio

- Nivel A: `Factory Method` para crear personajes/enemigos por clase.
- Nivel B: `State` (ciclo de partida), `Strategy` (IA enemiga), `Observer` (log y logros).

## Validación especifica

- Tests de reglas de combate y semilla determinística.
- Tests de inventario y crafting.
- Tests de persistencia de partida e historial de eventos.
