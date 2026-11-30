# Decorator — Cafetería con agregados apilables

Usá el patrón **Decorator** en `ar.unrn` para combinar bebidas base con múltiples agregados (incluso repetidos, como doble leche).

## Especificación

1. `Bebida` (interfaz):
   - `String descripcion()`
   - `double costo()`
2. Componentes base:
   - `CafeSimple`: descripción `"Café simple"`, costo `200.0`.
   - `TeVerde`: descripción `"Té verde"`, costo `150.0`.
3. `DecoradorBebida` (clase abstracta que implementa `Bebida` y envuelve una `Bebida` no nula).
4. Decoradores concretos:
   - `ConLeche`: agrega `", con leche"` y suma `50.0`.
   - `ConChocolate`: agrega `", con chocolate"` y suma `80.0`.
   - `ConCrema`: agrega `", con crema"` y suma `70.0`.
