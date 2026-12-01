# Carrito de compras con promociones combinables (Strategy)

Implementá en el paquete `ar.unrn` un carrito de compras con patrón **Strategy** para promociones:

- `ItemCarrito(String codigo, String categoria, double precioUnitario, int cantidad)`
- `Promocion` (interfaz funcional): `double calcularDescuento(List<ItemCarrito> items)`
- Implementaciones de `Promocion`:
  - `DescuentoPorcentajeCategoria(String categoria, double porcentaje)`: aplica `porcentaje` (0 < p <= 100) sobre el subtotal de esa categoría.
  - `PromocionDosPorUno(String codigoProducto)`: cada 2 unidades de ese producto, descuenta 1 unidad (`(cantidad / 2) * precioUnitario`).
- `CarritoCompras`:
  - `void agregarItem(ItemCarrito item)`
  - `void agregarPromocion(Promocion promo)`
  - `double subtotalBruto()`
  - `double totalAPagar()`: devuelve `max(0.0, subtotalBruto() - sumaDeDescuentos)`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Promocion {
    + calcularDescuento(List<ItemCarrito>) : double
  }
  class CarritoCompras {
    + agregarItem(ItemCarrito) : void
    + agregarPromocion(Promocion) : void
    + subtotalBruto() : double
    + totalAPagar() : double
  }
  class DescuentoPorcentajeCategoria {
    + <<create>> DescuentoPorcentajeCategoria(String, double)
    + calcularDescuento(List<ItemCarrito>) : double
  }
  class ItemCarrito <<record>> {
    + subtotal() : double
  }
  class PromocionDosPorUno {
    + <<create>> PromocionDosPorUno(String)
    + calcularDescuento(List<ItemCarrito>) : double
  }
}
Promocion <|.. DescuentoPorcentajeCategoria
Promocion <|.. PromocionDosPorUno
CarritoCompras ..> ItemCarrito
CarritoCompras ..> Promocion
DescuentoPorcentajeCategoria ..> ItemCarrito
Promocion ..> ItemCarrito
PromocionDosPorUno ..> ItemCarrito
```
