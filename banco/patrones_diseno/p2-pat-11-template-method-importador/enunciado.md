# Template Method — Esqueleto de importación y resumen de datos

Implementá el patrón **Template Method** en `ar.unrn` para definir el algoritmo fijo de importación de líneas de texto, dejando a las subclases la validación y el parseo específico.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  abstract class ImportadorDatos<T> {
    + importar(List<String>) : List<T>
  }
  class ImportadorEnterosPositivos
  class ImportadorProductos
  class ProductoImportado <<record>>
}
ImportadorDatos <|-- ImportadorEnterosPositivos
ImportadorDatos <|-- ImportadorProductos
```

## Especificación

1. `ImportadorDatos<T>` (clase abstracta):
   - `public final List<T> importar(List<String> lineas)`:
     - Valida `lineas != null`.
     - Ignora líneas en blanco (`isBlank()`).
     - Por cada línea no vacía llama a `validarLinea(linea)`; si es `true`, llama a `parsearLinea(linea)` y lo agrega al resultado; si es `false`, lanza `IllegalArgumentException("Línea inválida: " + linea)`.
     - Devuelve `List.copyOf(resultado)`.
   - `protected abstract boolean validarLinea(String linea);`
   - `protected abstract T parsearLinea(String linea);`

2. `ProductoImportado` (record): `(String nombre, double precio)`.
3. `ImportadorProductos` (extiende `ImportadorDatos<ProductoImportado>`):
   - Acepta líneas con formato `nombre;precio` donde `nombre` no es blanco y `precio >= 0`.
4. `ImportadorEnterosPositivos` (extiende `ImportadorDatos<Integer>`):
   - Acepta líneas que representen un entero `> 0`.
