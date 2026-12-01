# Árbol de segmentos para mínimo en rango (RMQ)

Implementá en el paquete `ar.unrn` la clase `SegmentTreeMin` para responder consultas de **mínimo en rango** y **actualización puntual** en tiempo **O(log n)**.

## Requisitos

- `public SegmentTreeMin(int[] datos)`: si `datos == null || datos.length == 0`, lanza `IllegalArgumentException`.
- `public void actualizar(int indice, int nuevoValor)`: reemplaza el valor en `indice` (`0 <= indice < n`).
- `public int minimoEnRango(int desde, int hasta)`: devuelve el mínimo en `[desde, hasta]` inclusive. Si `desde < 0 || hasta >= n || desde > hasta`, lanza `IllegalArgumentException`.
