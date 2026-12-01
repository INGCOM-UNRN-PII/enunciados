# Flyweight — Bosque con especies compartidas

Implementá el patrón **Flyweight** en `ar.unrn` para representar miles de árboles en un bosque compartiendo los datos intrínsecos de cada especie.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ArbolPlantado <<record>>
  class Bosque {
    + <<create>> Bosque(FabricaEspecies)
    + plantar(int, int, String, String, String) : void
    + arboles() : List<ArbolPlantado>
  }
  class EspecieArbol <<record>>
  class FabricaEspecies {
    + obtener(String, String, String) : EspecieArbol
    + cantidadEspeciesCacheadas() : int
  }
}
Bosque ..> ArbolPlantado
Bosque ..> FabricaEspecies
FabricaEspecies ..> EspecieArbol
```

## Especificación

1. `EspecieArbol` (record inmutable, Flyweight): `(String nombre, String colorFollaje, String textura)`.
2. `FabricaEspecies`:
   - `EspecieArbol obtener(String nombre, String colorFollaje, String textura)`: si ya existe una especie con esa combinación exacta, devuelve la instancia existente; caso contrario crea, almacena y devuelve la nueva.
   - `int cantidadEspeciesCacheadas()`.
3. `ArbolPlantado` (record, contexto extrínseco): `(int x, int y, EspecieArbol especie)`.
4. `Bosque`:
   - Constructor `Bosque(FabricaEspecies fabrica)`.
   - `void plantar(int x, int y, String nombreEspecie, String color, String textura)`.
   - `List<ArbolPlantado> arboles()`.
