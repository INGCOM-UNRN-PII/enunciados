## [2.2] Pedido y EstrategiaDescuento

El `Pedido` se pasa a sí mismo como argumento a la `EstrategiaDescuento`.

- El objeto descuento aplica la reducción sobre el pedido sin que este exponga sus precios individuales.
- Implementar al menos dos estrategias: `ViernesNegro` (porcentaje) y `CuponFijo` (monto).
