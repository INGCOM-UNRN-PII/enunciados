# Validadores Polimórficos de Formulario

Implementá la interfaz `Validador<T>` y validadores componibles en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Validador<T> {
    + esValido(T) : boolean
    + mensajeError() : String
  }
  class LongitudMinima {
    + <<create>> LongitudMinima(int)
    + esValido(String) : boolean
    + mensajeError() : String
  }
  class NoVacio {
    + esValido(String) : boolean
    + mensajeError() : String
  }
  class RangoNumerico {
    + <<create>> RangoNumerico(int, int)
    + esValido(Integer) : boolean
    + mensajeError() : String
  }
  class ValidadorCompuesto<T> {
    + <<create>> ValidadorCompuesto(List<Validador<T>>)
    + validar(T) : List<String>
    + esValido(T) : boolean
  }
}
Validador <|.. LongitudMinima
Validador <|.. NoVacio
Validador <|.. RangoNumerico
ValidadorCompuesto ..> Validador
```

## Requisitos
- Interfaz `Validador<T>`:
  - `boolean esValido(T valor);`
  - `String mensajeError();`
- Implementaciones:
  - `NoVacio implements Validador<String>`: válido si `valor != null && !valor.isBlank()`. Mensaje: `"El campo no puede estar vacío"`.
  - `LongitudMinima(int minimo) implements Validador<String>`: `minimo >= 1` (`IllegalArgumentException`). Válido si `valor != null && valor.length() >= minimo`. Mensaje: `"Longitud mínima requerida: " + minimo`.
  - `RangoNumerico(int min, int max) implements Validador<Integer>`: `min <= max` (`IllegalArgumentException`). Válido si `valor != null && valor >= min && valor <= max`. Mensaje: `"El valor debe estar entre " + min + " y " + max`.
- `ValidadorCompuesto<T>`:
  - Constructor `ValidadorCompuesto(List<Validador<T>> reglas)` (lista no nula ni con elementos nulos, copia defensiva).
  - `List<String> validar(T valor)`: retorna la lista de `mensajeError()` de todas las reglas que fallaron (en orden).
  - `boolean esValido(T valor)`: `true` si `validar(valor).isEmpty()`.
