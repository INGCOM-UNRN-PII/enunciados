# Specification — Filtros combinables de productos

Implementá el patrón **Specification** en `ar.unrn` para componer reglas de filtrado (`and`, `or`, `not`) sobre productos de un catálogo.

## Especificación

1. `Producto` (record): `(String nombre, String categoria, double precio, int stock)`.
2. `Especificacion<T>` (interfaz funcional):
   - `boolean cumple(T candidato)`
   - Métodos default: `and(Especificacion<T> otra)`, `or(Especificacion<T> otra)`, `not()`.
3. Especificaciones concretas:
   - `PorCategoria(String categoria)`
   - `PrecioMaximo(double maximo)`
   - `ConStockDisponible()` (stock > 0)
4. `BuscadorProductos`:
   - `List<Producto> filtrar(List<Producto> productos, Especificacion<Producto> spec)`
