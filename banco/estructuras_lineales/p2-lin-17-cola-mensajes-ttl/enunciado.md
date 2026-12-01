# Cola de mensajes con capacidad máxima y TTL

Implementá en el paquete `ar.unrn` la clase `ColaMensajesTTL<T>` que almacene mensajes con un tiempo de vida (`ttlMillis`) y una capacidad máxima. Para facilitar las pruebas determinísticas, la clase recibe un `LongSupplier reloj` que devuelve el tiempo actual en milisegundos.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ColaMensajesTTL<T> {
    + <<create>> ColaMensajesTTL(int, long, LongSupplier)
    + publicar(T) : void
    + consumir() : Optional<T>
    + vigentes() : int
  }
}
```

## Requisitos

- `public ColaMensajesTTL(int capacidadMaxima, long ttlMillis, LongSupplier reloj)`: valida que `capacidadMaxima > 0`, `ttlMillis > 0` y `reloj != null`; caso contrario lanza `IllegalArgumentException`.
- `public void publicar(T mensaje)`: si `mensaje == null`, lanza `IllegalArgumentException`. Primero purga los mensajes expirados (`tiempoActual - timestamp >= ttlMillis`). Si tras purgar la cola sigue llena, descarta el mensaje más antiguo antes de encolar el nuevo.
- `public Optional<T> consumir()`: purga mensajes expirados y, si queda alguno vigente, extrae y devuelve el más antiguo envuelto en `Optional.of(...)`; si no hay mensajes vigentes, devuelve `Optional.empty()`.
- `public int vigentes()`: purga mensajes expirados y devuelve la cantidad de mensajes vigentes.
