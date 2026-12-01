# TPI 2026 - Anexo de Dominio: Gestion de Seguros

Este anexo se rige por `TPI-2026-UNIFICADO.md`. Todas las reglas de TP8 y TP9 son obligatorias y deben reutilizarse.

## Modelo del dominio

- `MultiGestorSeguros`: administra multiples compañías.
- `compañía`: unidad operativa con líneas de cobertura.
- `póliza`: item operativo con ID, vigencia, prima y estado.
- `Asegurado`: actor principal (DNI/CUIT único).
- `Eventopóliza`: historial inmutable de emisión, endosos y siniestros.

Cada `compañía` debe incorporar una agenda reutilizada de TP9 para asegurados, productores y peritos.

### 🧩 Diagrama de clases

```plantuml
:caption: Modelo del dominio del anexo, según los roles de la consigna unificada: el gestor administra las unidades, cada unidad tiene sus ítems operativos y cada ítem su historial de eventos.
:name: diagrama-clases
hide empty members
set separator none
skinparam shadowing false
skinparam classAttributeIconSize 0
class MultiGestorSeguros <<gestor>>
class Asegurado <<actor>>
class "Eventopóliza" as Eventopoliza <<evento>>
```

## Casos de uso mínimos

1. Crear y eliminar compañía.
2. Emitir, renovar, suspender y cancelar pólizas.
3. Asociar asegurado a póliza.
4. Buscar póliza por ID y asegurado por identificador.
5. Listar pólizas por vencimiento y por estado.
6. Registrar eventos de póliza (emisión, pago, endoso, denuncia).
7. Obtener métricas por compañía y globales.
8. Limpiar compañía sin afectar otras.

## Reglas de negocio obligatorias

- No duplicar póliza por ID.
- No permitir cobertura activa sin prima vigente.
- [Complejidad extra] Motor de reglas para liquidación de siniestros por tipo de cobertura.
- Endosos deben recalcular prima y quedar auditados.
- Historial de póliza append-only.

## Métricas mínimas

- Prima emitida y cobrada por periodo.
- Siniestralidad por línea de cobertura.
- Tiempo promedio de liquidación de siniestros.

## Patrones sugeridos para este dominio

- Nivel A: `Abstract Factory` para productos de seguro por ramo.
- Nivel B: `Strategy` (tarificación/liquidación), `Command` (endosos auditables), `State` (ciclo de póliza).

## Validación especifica

- Tests de vigencia de prima y suspensión automática.
- Tests de reglas de liquidación por cobertura.
- Tests de persistencia de historial de póliza y siniestros.
