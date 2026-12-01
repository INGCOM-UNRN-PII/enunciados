# Caché en memoria con snapshot periódico y recuperación

Implementá en el paquete `ar.unrn` la clase `CachePersistente` que combine un archivo de snapshot y un archivo de log de operaciones (WAL) para no perder datos ante reinicios:

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class CachePersistente {
    + <<create>> CachePersistente(Path, Path)
    + poner(String, String) : void
    + eliminar(String) : boolean
    + obtener(String) : Optional<String>
    + tamanio() : int
    + compactarSnapshot() : void
  }
}
```

## Requisitos

- `public CachePersistente(Path snapshot, Path wal)`: al construirse, carga primero el `snapshot` (si existe) y luego aplica las operaciones pendientes del `wal` (si existe).
- `public void poner(String clave, String valor)`: actualiza memoria y registra `PUT	clave	valor` en `wal`.
- `public boolean eliminar(String clave)`: remueve de memoria y registra `DEL	clave` en `wal`.
- `public Optional<String> obtener(String clave)`
- `public int tamanio()`
- `public void compactarSnapshot()`: vuelca el estado actual de memoria al archivo `snapshot` y vacía/elimina el archivo `wal`.
