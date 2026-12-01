# Almacén clave-valor en archivo con índice en memoria

Implementá en el paquete `ar.unrn` la clase `AlmacenClaveValor` (inspirado en Bitcask): un log append-only en disco respaldado por `RandomAccessFile` y un índice en memoria `Map<String, Long>` que apunta al offset en bytes de cada clave vigente.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class AlmacenClaveValor {
    + <<create>> AlmacenClaveValor(Path)
    + poner(String, String) : void
    + obtener(String) : Optional<String>
    + eliminar(String) : boolean
    + tamanio() : int
  }
}
```

## Requisitos

- `public AlmacenClaveValor(Path archivo)`: si `archivo` ya existe, reconstruye el índice en memoria recorriendo las entradas registradas.
- `public void poner(String clave, String valor)`: agrega un registro al final del archivo y actualiza el índice en memoria. Lanza `IllegalArgumentException` si `clave` o `valor` son nulos o `clave.isBlank()`.
- `public Optional<String> obtener(String clave)`: busca el offset en el índice en memoria y lee el valor directamente desde esa posición del archivo.
- `public boolean eliminar(String clave)`: registra un marcador de borrado (tombstone) en el archivo y remueve la clave del índice.
- `public int tamanio()`: cantidad de claves vigentes.
