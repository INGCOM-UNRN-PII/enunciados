# Rate Limiter de ventana deslizante con RelojMillis

Implementá en el paquete `ar.unrn`:

1. `RelojMillis` (interfaz ya provista): `long millis();`.
2. `LimitadorTasa`:
   - Constructor `public LimitadorTasa(RelojMillis reloj, int maxPeticiones, long ventanaMs)`:
     - `reloj != null`, `maxPeticiones >= 1`, `ventanaMs >= 1` (`IllegalArgumentException`).
   - `public boolean permitir(String cliente)`:
     - Si `cliente == null || cliente.isBlank()`, lanza `IllegalArgumentException`.
     - Sea `ahora = reloj.millis()`. Descarta marcas de tiempo previas de ese cliente que tengan `marca <= ahora - ventanaMs` (ya salieron de la ventana).
     - Si quedan `< maxPeticiones` marcas activas, registra `ahora` y devuelve `true`. Caso contrario devuelve `false` sin registrar.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface RelojMillis {
    + millis() : long
  }
  class LimitadorTasa {
    + <<create>> LimitadorTasa(RelojMillis, int, long)
    + permitir(String) : boolean
  }
}
LimitadorTasa ..> RelojMillis
```
