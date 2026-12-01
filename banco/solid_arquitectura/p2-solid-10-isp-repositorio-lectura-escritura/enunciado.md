# ISP — Segregación de repositorios en lectura y escritura

Separar las operaciones de lectura de las de escritura evita que un servicio de consulta dependa de métodos de modificación. Implementá esta segregación en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EscritorProductos {
    + guardar(Producto) : void
    + eliminar(String) : boolean
  }
  interface LectorProductos {
    + buscarPorCodigo(String) : Optional<Producto>
    + listarTodos() : List<Producto>
  }
  class Producto <<record>>
  class RepositorioProductosMemoria {
    + buscarPorCodigo(String) : Optional<Producto>
    + listarTodos() : List<Producto>
    + guardar(Producto) : void
    + eliminar(String) : boolean
  }
  class ServicioCatalogo {
    + <<create>> ServicioCatalogo(LectorProductos)
    + disponiblesConStock() : List<Producto>
    + valorTotalInventario() : double
  }
  class ServicioInventario {
    + <<create>> ServicioInventario(LectorProductos, EscritorProductos)
    + reponerStock(String, int) : void
  }
}
EscritorProductos <|.. RepositorioProductosMemoria
LectorProductos <|.. RepositorioProductosMemoria
EscritorProductos ..> Producto
LectorProductos ..> Producto
RepositorioProductosMemoria ..> Producto
ServicioCatalogo ..> LectorProductos
ServicioCatalogo ..> Producto
ServicioInventario ..> EscritorProductos
ServicioInventario ..> LectorProductos
```

## Especificación

1. `Producto` (record): `(String codigo, String nombre, double precio, int stock)`.
   - Validar en constructor compacto: `codigo` y `nombre` no blancos, `precio >= 0`, `stock >= 0`.

2. `LectorProductos` (interfaz):
   - `Optional<Producto> buscarPorCodigo(String codigo)`
   - `List<Producto> listarTodos()`

3. `EscritorProductos` (interfaz):
   - `void guardar(Producto producto)`
   - `boolean eliminar(String codigo)`

4. `RepositorioProductosMemoria` (implementa `LectorProductos` y `EscritorProductos`).

5. `ServicioCatalogo` (depende **únicamente** de `LectorProductos`):
   - `List<Producto> disponiblesConStock()`: devuelve productos con `stock > 0`.
   - `double valorTotalInventario()`: suma de `precio * stock`.

6. `ServicioInventario` (depende de `LectorProductos` y `EscritorProductos`):
   - `void reponerStock(String codigo, int cantidad)`: suma `cantidad > 0` al stock del producto existente (si no existe, `IllegalStateException`).
