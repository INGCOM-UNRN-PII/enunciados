# TPI 2026 - Anexo de Dominio: Inmobiliaria

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorInmobiliario`: administra multiples sucursales.
- `Sucursal`: unidad operativa con cartera de propiedades.
- `Operación`: item operativo con ID, tipo y estado (venta/alquiler).
- `ClienteInmobiliario`: actor principal (DNI/CUIT único).
- `EventoOperación`: historial inmutable de visitas, ofertas y cierres.

Cada `Sucursal` debe incorporar una agenda reutilizada de TP9 para clientes y propietarios.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorInmobiliario <<gestor>>
class Sucursal <<unidad>>
class "Operación" as Operacion <<ítem>>
class ClienteInmobiliario <<actor>>
class "EventoOperación" as EventoOperacion <<evento>>
MultiGestorInmobiliario "1" o-- "*" Sucursal : administra
Sucursal "1" *-- "*" Operacion
Operacion "*" --> "1" ClienteInmobiliario
Operacion "1" *-- "*" EventoOperacion : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Sucursal *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar sucursal.
2. Registrar y despublicar propiedades.
3. Crear, negociar y cerrar operaciónes.
4. Asociar cliente y propiedad a operación.
5. Buscar operación por ID y cliente por identificador.
6. Listar operaciónes por fecha y por estado.
7. Registrar eventos de operación (visita, oferta, contraoferta, firma).
8. Obtener métricas por sucursal y globales.
9. Limpiar sucursal sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar operación por ID.
- Una propiedad no puede tener dos operaciónes activas incompatibles.
- [Complejidad extra] Pipeline de ofertas con vencimiento y aceptación automática por regla.
- Comisión calculada por tipo de operación y monto.
- Historial de operación append-only.

## Métricas mínimas

- Tiempo promedio de cierre por tipo.
- Volumen total operado por sucursal.
- Tasa de conversión visita->cierre.

## Patrones sugeridos para este dominio

- Nivel A: `Facade` para integrar Agenda TP9 con actores comerciales.
- Nivel B: `Strategy` (comisiónes y evaluación de ofertas), `State` (ciclo de operación), `Observer` (notificaciónes).

## Validación especifica

- Tests de operaciónes incompatibles sobre la misma propiedad.
- Tests de pipeline de ofertas y vencimientos.
- Tests de persistencia de historial y cierres.
