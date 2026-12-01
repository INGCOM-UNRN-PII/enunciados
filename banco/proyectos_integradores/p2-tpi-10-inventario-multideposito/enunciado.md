# Gestor de inventario multi-depósito con transferencias y reporte

Implementá en el paquete `ar.unrn` un gestor de inventario distribuido en múltiples depósitos:

- `StockInsuficienteException extends RuntimeException`
- `InventarioService`:
  - `void ingresar(String deposito, String sku, int cantidad)` (`cantidad > 0`, cadenas no vacías).
  - `int stockEn(String deposito, String sku)` (devuelve `0` si no hay registro).
  - `int stockTotal(String sku)` (suma en todos los depósitos).
  - `void transferir(String origen, String destino, String sku, int cantidad)`:
    - Operación atómica: si `origen` no tiene al menos `cantidad`, lanza `StockInsuficienteException` sin modificar ningún depósito.
    - Si `origen.equals(destino)` o `cantidad <= 0`, lanza `IllegalArgumentException`.
  - `List<String> skusBajoStock(int umbralMinimo)`: devuelve ordenados alfabéticamente los SKUs cuyo `stockTotal(sku) < umbralMinimo`.
  - `void generarReporte(Path destino) throws IOException`: escribe líneas `sku=stockTotal` ordenadas alfabéticamente por SKU.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class InventarioService {
    + ingresar(String, String, int) : void
    + stockEn(String, String) : int
    + stockTotal(String) : int
    + transferir(String, String, String, int) : void
    + skusBajoStock(int) : List<String>
    + generarReporte(Path) : void
  }
  class StockInsuficienteException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- StockInsuficienteException
```
