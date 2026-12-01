# Decorator — Cafetería con agregados apilables

Usá el patrón **Decorator** en `ar.unrn` para combinar bebidas base con múltiples agregados (incluso repetidos, como doble leche).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Bebida {
    + descripcion() : String
    + costo() : double
  }
  class CafeSimple {
    + descripcion() : String
    + costo() : double
  }
  class ConChocolate {
    + <<create>> ConChocolate(Bebida)
    + descripcion() : String
    + costo() : double
  }
  class ConCrema {
    + <<create>> ConCrema(Bebida)
    + descripcion() : String
    + costo() : double
  }
  class ConLeche {
    + <<create>> ConLeche(Bebida)
    + descripcion() : String
    + costo() : double
  }
  abstract class DecoradorBebida {
    + <<create>> DecoradorBebida(Bebida)
  }
  class TeVerde {
    + descripcion() : String
    + costo() : double
  }
}
Bebida <|.. CafeSimple
Bebida <|.. DecoradorBebida
Bebida <|.. TeVerde
DecoradorBebida <|-- ConChocolate
DecoradorBebida <|-- ConCrema
DecoradorBebida <|-- ConLeche
ConChocolate ..> Bebida
ConCrema ..> Bebida
ConLeche ..> Bebida
```

## Especificación

1. `Bebida` (interfaz):
   - `String descripcion()`
   - `double costo()`
2. Componentes base:
   - `CafeSimple`: descripción `"Café simple"`, costo `200.0`.
   - `TeVerde`: descripción `"Té verde"`, costo `150.0`.
3. `DecoradorBebida` (clase abstracta que implementa `Bebida` y envuelve una `Bebida` no nula).
4. Decoradores concretos:
   - `ConLeche`: agrega `", con leche"` y suma `50.0`.
   - `ConChocolate`: agrega `", con chocolate"` y suma `80.0`.
   - `ConCrema`: agrega `", con crema"` y suma `70.0`.
