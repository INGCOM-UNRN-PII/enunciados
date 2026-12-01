# TPI 2026 - Anexo de Dominio: Cadena de Frio (sin agenda)

Este anexo se rige por `TPI-2026-UNIFICADO.md`, en **Línea B - Sin Agenda**.

## Modelo del dominio

- `MultiGestorFrio`: administra multiples centros de frio.
- `CentroFrio`: unidad operativa con cámaras y rutas.
- `LoteTermico`: item operativo con ID, rango objetivo y estado.
- `Contenedor`: actor técnico con ID único.
- `EventoTermico`: historial inmutable de lecturas y desvío.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorFrio <<gestor>>
class CentroFrio <<unidad>>
class LoteTermico <<ítem>>
class Contenedor <<actor>>
class EventoTermico <<evento>>
MultiGestorFrio "1" o-- "*" CentroFrio : administra
CentroFrio "1" *-- "*" LoteTermico
LoteTermico "*" --> "1" Contenedor
LoteTermico "1" *-- "*" EventoTermico : historial
```

## Casos de uso mínimos

1. Crear y eliminar centro de frío.
2. Registrar y cerrar lotes térmicos.
3. Asignar contenedores a lotes.
4. Buscar lote por ID y contenedor por ID.
5. Listar lotes por riesgo térmico y vencimiento.
6. Registrar eventos (lectura, desvío, corrección, descarte).
7. Obtener métricas por centro y globales.
8. Limpiar centro sin afectar otros.

## Reglas de negocio obligatorias

- No duplicar lotes por ID.
- No permitir cierre de lote con desvío crítico sin acción correctiva.
- [Complejidad extra] Regla de descarte automático según duración y magnitud del desvío.
- Las lecturas fuera de frecuencia obligan alerta.
- Historial térmico append-only.

## Métricas mínimas

- Porcentaje de lotes conformes.
- Tiempo promedio fuera de rango por lote.
- Mermas por descarte térmico.

## Patrones sugeridos para este dominio

- Nivel A: `Abstract Factory` para lotes por tipo de producto.
- Nivel B: `State` (ciclo del lote), `Strategy` (evaluación de riesgo), `Observer` (alertas en tiempo real).

## Validación especifica

- Tests de reglas de descarte por desvío.
- Tests de alertas por frecuencia de lectura.
- Tests de persistencia de trazabilidad térmica.

## Reutilización obligatoria (sin agenda)

- Reutilizar al menos 2 componentes de TP8.
- Reutilizar al menos 1 componente transversal de TP9.
