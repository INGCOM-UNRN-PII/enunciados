# Composite — Árbol de archivos y carpetas con cálculo de tamaño

Implementá el patrón **Composite** en `ar.unrn` para representar un árbol jerárquico de archivos y carpetas.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ElementoSistema {
    + nombre() : String
    + tamanioBytes() : long
    + cantidadArchivos() : int
  }
  class Archivo {
    + <<create>> Archivo(String, long)
    + nombre() : String
    + tamanioBytes() : long
    + cantidadArchivos() : int
  }
  class Carpeta {
    + <<create>> Carpeta(String)
    + agregar(ElementoSistema) : void
    + hijos() : List<ElementoSistema>
    + nombre() : String
    + tamanioBytes() : long
    + cantidadArchivos() : int
  }
}
ElementoSistema <|.. Archivo
ElementoSistema <|.. Carpeta
```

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
