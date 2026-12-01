# Prototype — Clonación profunda de plantillas de contrato

Implementá el patrón **Prototype** en `ar.unrn` para clonar plantillas de contrato con copia profunda de sus cláusulas, evitando efectos colaterales sobre la plantilla original.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Clonable<T> {
    + clonar() : T
  }
  class PlantillaContrato {
    + <<create>> PlantillaContrato(String, List<String>)
    + titulo() : String
    + cambiarTitulo(String) : void
    + clausulas() : List<String>
    + agregarClausula(String) : void
    + clonar() : PlantillaContrato
  }
  class RegistroPlantillas {
    + registrar(String, PlantillaContrato) : void
    + crearDesde(String) : PlantillaContrato
  }
}
Clonable <|.. PlantillaContrato
RegistroPlantillas ..> PlantillaContrato
```

## Especificación

1. `Clonable<T>` (interfaz): `T clonar()`.
2. `PlantillaContrato` (implementa `Clonable<PlantillaContrato>`):
   - Constructor `PlantillaContrato(String titulo, List<String> clausulas)`.
   - `String titulo()`, `void cambiarTitulo(String nuevoTitulo)`.
   - `List<String> clausulas()`, `void agregarClausula(String clausula)`.
   - `PlantillaContrato clonar()`: devuelve una nueva instancia con copia independiente de la lista de cláusulas.
3. `RegistroPlantillas`:
   - `void registrar(String clave, PlantillaContrato plantilla)`
   - `PlantillaContrato crearDesde(String clave)`: devuelve un clon de la plantilla registrada (lanza `IllegalArgumentException` si la clave no existe).
