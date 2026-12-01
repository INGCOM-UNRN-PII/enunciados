# Observer — Sala de subastas con notificación a ofertantes

Implementá el patrón **Observer** en `ar.unrn` para notificar automáticamente a los postores suscriptos cada vez que se registra una nueva oferta superadora en una subasta.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ObservadorSubasta {
    + actualizar(String, Oferta) : void
  }
  class Oferta <<record>>
  class PostorRegistrado {
    + <<create>> PostorRegistrado(String)
    + nombre() : String
    + actualizar(String, Oferta) : void
    + notificaciones() : List<String>
  }
  class Subasta {
    + <<create>> Subasta(String, double)
    + suscribir(ObservadorSubasta) : void
    + desuscribir(ObservadorSubasta) : void
    + ofertar(String, double) : void
    + mejorOferta() : Optional<Oferta>
  }
}
ObservadorSubasta <|.. PostorRegistrado
ObservadorSubasta ..> Oferta
PostorRegistrado ..> Oferta
Subasta ..> ObservadorSubasta
Subasta ..> Oferta
```

## Especificación

1. `Oferta` (record): `(String postor, double monto)`.
2. `ObservadorSubasta` (interfaz):
   - `void actualizar(String articulo, Oferta nuevaOferta)`
3. `PostorRegistrado` (implementa `ObservadorSubasta`):
   - `PostorRegistrado(String nombre)`
   - `String nombre()`
   - `List<String> notificaciones()`: guarda `"<articulo>:<postor>:<monto:.2f>"` (usando `Locale.US`).
4. `Subasta` (sujeto):
   - `Subasta(String articulo, double precioBase)` (`articulo` no blanco, `precioBase >= 0`).
   - `void suscribir(ObservadorSubasta obs)` (evitar duplicados).
   - `void desuscribir(ObservadorSubasta obs)`.
   - `void ofertar(String postor, double monto)`: si `monto <= montoActual` (inicialmente `precioBase`), lanza `IllegalArgumentException`; si es mayor, actualiza el monto actual y notifica a todos los observadores.
   - `Optional<Oferta> mejorOferta()`.
