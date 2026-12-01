# Árbol de segmentos para mínimo en rango (RMQ)

Implementá en el paquete `ar.unrn` la clase `SegmentTreeMin` para responder consultas de **mínimo en rango** y **actualización puntual** en tiempo **O(log n)**.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class SegmentTreeMin {
    + <<create>> SegmentTreeMin(int[])
    + actualizar(int, int) : void
    + minimoEnRango(int, int) : int
  }
}
```

## Requisitos

- `public SegmentTreeMin(int[] datos)`: si `datos == null || datos.length == 0`, lanza `IllegalArgumentException`.
- `public void actualizar(int indice, int nuevoValor)`: reemplaza el valor en `indice` (`0 <= indice < n`).
- `public int minimoEnRango(int desde, int hasta)`: devuelve el mínimo en `[desde, hasta]` inclusive. Si `desde < 0 || hasta >= n || desde > hasta`, lanza `IllegalArgumentException`.
