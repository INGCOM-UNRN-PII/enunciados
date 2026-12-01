# Importador de Productos con `@TempDir`

Implementá `ImportadorProductos` y `ProductoImportado` en `ar.unrn`. En los tests usá `@TempDir Path tempDir` para crear archivos temporales aislados.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ImportadorProductos {
    + importar(Path) : List<ProductoImportado>
  }
  class ProductoImportado <<record>>
}
ImportadorProductos ..> ProductoImportado
```

## Especificación
- `ProductoImportado(String codigo, String nombre, double precio)`.
- `List<ProductoImportado> importar(Path archivo) throws IOException`:
  - Si `archivo == null` o no existe, lanzá `IllegalArgumentException`.
  - Formato de cada línea: `codigo|nombre|precio` (ignorar líneas en blanco).
  - Precio debe ser `> 0`. Ante error de formato, lanzá `IllegalArgumentException`.
