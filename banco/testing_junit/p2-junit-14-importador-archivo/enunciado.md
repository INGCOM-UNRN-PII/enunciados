# Importador de Productos con `@TempDir`

Implementá `ImportadorProductos` y `ProductoImportado` en `ar.unrn`. En los tests usá `@TempDir Path tempDir` para crear archivos temporales aislados.

## Especificación
- `ProductoImportado(String codigo, String nombre, double precio)`.
- `List<ProductoImportado> importar(Path archivo) throws IOException`:
  - Si `archivo == null` o no existe, lanzá `IllegalArgumentException`.
  - Formato de cada línea: `codigo|nombre|precio` (ignorar líneas en blanco).
  - Precio debe ser `> 0`. Ante error de formato, lanzá `IllegalArgumentException`.
