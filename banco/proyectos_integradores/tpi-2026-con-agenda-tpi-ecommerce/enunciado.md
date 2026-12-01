# TPI 2026 - Anexo de Dominio: E-commerce

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorTiendas`: administra multiples tiendas.
- `Tienda`: unidad operativa con catálogo y políticas comerciales.
- `Pedido`: item operativo con ID, estado, total y entrega.
- `Cliente`: actor principal (email o DNI único).
- `EventoPedido`: historial inmutable del ciclo del pedido.

Cada `Tienda` debe incorporar una agenda reutilizada de TP9 para clientes y contactos operativos.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorTiendas <<gestor>>
class Tienda <<unidad>>
class Pedido <<ítem>>
class Cliente <<actor>>
class EventoPedido <<evento>>
MultiGestorTiendas "1" o-- "*" Tienda : administra
Tienda "1" *-- "*" Pedido
Pedido "*" --> "1" Cliente
Pedido "1" *-- "*" EventoPedido : historial
class "Agenda (TP9)" as Agenda #f4f4f4
Tienda *-- Agenda
```

## Casos de uso mínimos

1. Crear y eliminar tienda.
2. Registrar y despublicar productos del catálogo.
3. Crear, pagar, despachar y cancelar pedidos.
4. Asociar cliente al pedido.
5. Buscar pedido por ID y cliente por identificador.
6. Listar pedidos por fecha y por estado.
7. Registrar eventos de pedido (pago, despacho, entrega, devolución).
8. Obtener métricas por tienda y globales.
9. Limpiar tienda sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar pedido por ID.
- No confirmar pedido sin stock suficiente.
- [Complejidad extra] Reglas de promoción combinables por estrategia (porcentaje, monto fijo, envío gratis).
- Reintegro parcial o total en devoluciónes según estado de entrega.
- Historial de pedido append-only.

## Métricas mínimas

- Facturación bruta y neta.
- Tasa de cancelación y devolución.
- Tiempo promedio desde pago hasta entrega.

## Patrones sugeridos para este dominio

- Nivel A: `Abstract Factory` para construir pedidos/cupones por canal.
- Nivel B: `Strategy` (promociónes y costos), `State` (ciclo del pedido), `Observer` (notificaciónes).

## Validación especifica

- Tests de stock insuficiente y consistencia de inventario.
- Tests de combinación de promociónes.
- Tests de persistencia de historial de pedido y devoluciónes.
