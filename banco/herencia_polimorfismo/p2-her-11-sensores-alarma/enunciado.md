# Central de Alarma con Sensores

Implementá la interfaz `Sensor` (`String id();`, `boolean enAlerta();`) en `ar.unrn`:
- `SensorTemperatura(String id, double umbralMaximo)`: `actualizarLectura(double temp)`, alerta si `lectura > umbralMaximo`.
- `SensorPuerta(String id)`: `abrir()`, `cerrar()`, alerta si está abierta.
- `CentralAlarma`: `agregarSensor(Sensor s)`, `List<String> idsEnAlerta()`, `boolean hayAlerta()`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Sensor {
    + id() : String
    + enAlerta() : boolean
  }
  class CentralAlarma {
    + agregarSensor(Sensor) : void
    + idsEnAlerta() : List<String>
    + hayAlerta() : boolean
  }
  class SensorPuerta {
    + <<create>> SensorPuerta(String)
    + abrir() : void
    + cerrar() : void
    + id() : String
    + enAlerta() : boolean
  }
  class SensorTemperatura {
    + <<create>> SensorTemperatura(String, double)
    + actualizarLectura(double) : void
    + id() : String
    + enAlerta() : boolean
  }
}
Sensor <|.. SensorPuerta
Sensor <|.. SensorTemperatura
CentralAlarma ..> Sensor
```
