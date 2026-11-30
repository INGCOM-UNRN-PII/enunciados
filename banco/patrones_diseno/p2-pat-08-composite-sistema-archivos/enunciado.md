# Composite — Árbol de archivos y carpetas con cálculo de tamaño

Implementá el patrón **Composite** en `ar.unrn` para representar un árbol jerárquico de archivos y carpetas.

## Especificación

1. `ElementoSistema` (interfaz):
   - `String nombre()`
   - `long tamanioBytes()`
   - `int cantidadArchivos()`
2. `Archivo` (hoja, implementa `ElementoSistema`):
   - `Archivo(String nombre, long tamanioBytes)` (`nombre` no blanco, `tamanioBytes >= 0`).
   - `cantidadArchivos()` devuelve `1`.
3. `Carpeta` (compuesto, implementa `ElementoSistema`):
   - `Carpeta(String nombre)`
   - `void agregar(ElementoSistema elemento)`: si `elemento == null` o `elemento == this` lanza `IllegalArgumentException`.
   - `List<ElementoSistema> hijos()` (inmutable).
   - `tamanioBytes()`: suma recursiva de los hijos.
   - `cantidadArchivos()`: suma recursiva de `cantidadArchivos()` de los hijos (una carpeta vacía tiene `0` archivos).
