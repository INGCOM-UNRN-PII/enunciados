# proyecto-gradle

Plantilla de proyectos empleando Gradle y configurado con:

1. [Checkstyle](https://checkstyle.sourceforge.io/)
2. [PMD](https://pmd.github.io/)
3. [SpotBugs](https://spotbugs.github.io/)
4. [JACOCO](https://www.jacoco.org/jacoco/)

Las reglas empleadas están orientadas para su uso en una cátedra por lo que se revisa
una gran cantidad de detalles. Las mismas están en revisión continua para ver lo que 
realmente hace falta aplicar.

Esta [ReviewDog](https://github.com/reviewdog/reviewdog) en el repositorio pero desactivado.

Implementar la persistencia de objetos de dominio implementando las interfaces `Almacenable`, `Dematerializable` y `Materializable` (serialización a `Map<String, Object>`) y su excepción `PersistenciaException` provistas en `starter/ar/unrn/persistencia/`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn.ejemplo {
  class Direccion {
    + dematerialidaor() : Dematerializable<Direccion>
    + materializador(Map<String, Object>) : Materializable<Direccion>
  }
  class Persona {
    + <<create>> Persona(String, Integer)
    + dematerialidaor() : Dematerializable<Persona>
    + materializador(Map<String, Object>) : Materializable<Persona>
  }
}
package ar.unrn.persistencia {
  interface Almacenable<T> {
    + materializador(Map<String, Object>) : Materializable<T>
    + dematerialidaor() : Dematerializable<T>
  }
  interface Dematerializable<T> {
    + desmaterializar() : Map<String, Object>
  }
  interface Materializable<T> {
    + materializar() : T
  }
  class PersistenciaException <<exception>>
}
class Exception #f4f4f4
Almacenable <|.. Direccion
Almacenable <|.. Persona
Exception <|-- PersistenciaException
Almacenable ..> Dematerializable
Almacenable ..> Materializable
Direccion ..> Dematerializable
Direccion ..> Materializable
Persona ..> Dematerializable
Persona ..> Materializable
```
