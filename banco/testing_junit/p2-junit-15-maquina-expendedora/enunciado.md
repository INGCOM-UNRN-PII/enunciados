# Máquina Expendedora

Implementá `MaquinaExpendedora` en `ar.unrn` y verificá todos sus casos borde.

## Especificación
- `void cargarProducto(String codigo, int precioCentavos, int stock)`: carga o suma stock de un producto (`precioCentavos > 0`, `stock > 0`).
- `void insertarMoneda(int centavos)`: suma saldo ingresado (`centavos > 0`).
- `int comprar(String codigo)`:
  - Si el producto no existe o tiene stock 0, lanzá `IllegalStateException`.
  - Si el saldo ingresado es menor al precio, lanzá `IllegalStateException`.
  - Descuenta 1 unidad de stock, calcula el vuelto (`saldo - precio`), reinicia el saldo a 0 y devuelve el vuelto.
- `int cancelarYDevolver()`: devuelve el saldo acumulado y lo reinicia a 0.
