# State — Máquina expendedora con estados de operación

Implementá el patrón **State** en `ar.unrn` para modelar una máquina expendedora con estados `SinMoneda`, `ConMoneda` y `SinStock`.

## Especificación

1. `EstadoMaquina` (interfaz):
   - `String insertarMoneda(MaquinaExpendedora maquina)`
   - `String expulsarMoneda(MaquinaExpendedora maquina)`
   - `String dispensar(MaquinaExpendedora maquina)`

2. `MaquinaExpendedora` (contexto):
   - Constructor `MaquinaExpendedora(int stockInicial)` (`stockInicial >= 0`). Si `> 0` inicia en estado `"SIN_MONEDA"`, si es `0` inicia en `"SIN_STOCK"`.
   - Métodos delegados: `insertarMoneda()`, `expulsarMoneda()`, `dispensar()`.
   - `int stock()`, `String nombreEstado()`.
   - Métodos paquete/públicos para transición: `cambiarEstado(EstadoMaquina nuevo)`, `descontarStock()`.

3. Comportamiento por estado:
   - `SinMoneda` (`"SIN_MONEDA"`):
     - `insertarMoneda`: pasa a `ConMoneda`, devuelve `"Moneda aceptada"`.
     - `expulsarMoneda`: devuelve `"No hay moneda"`.
     - `dispensar`: devuelve `"Inserte una moneda primero"`.
   - `ConMoneda` (`"CON_MONEDA"`):
     - `insertarMoneda`: devuelve `"Ya hay una moneda insertada"`.
     - `expulsarMoneda`: pasa a `SinMoneda`, devuelve `"Moneda devuelta"`.
     - `dispensar`: descuenta 1 unidad de stock; si queda `stock > 0` pasa a `SinMoneda`, si queda `0` pasa a `SinStock`; devuelve `"Producto entregado"`.
   - `SinStock` (`"SIN_STOCK"`):
     - `insertarMoneda`: devuelve `"Máquina sin stock"`.
     - `expulsarMoneda`: devuelve `"No hay moneda"`.
     - `dispensar`: devuelve `"Máquina sin stock"`.
