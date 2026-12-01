# Adapter — Adaptación de sensor legado en Fahrenheit a Celsius

Tenés un monitor térmico que trabaja exclusivamente en grados Celsius (`SensorTemperaturaCelsius`), pero debés integrar un sensor legado (`SensorFahrenheitLegado`) que no podés modificar. Aplicá el patrón **Adapter** en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface SensorTemperaturaCelsius {
    + leerCelsius() : double
  }
  class AdaptadorSensorTemperatura {
    + <<create>> AdaptadorSensorTemperatura(SensorFahrenheitLegado)
    + leerCelsius() : double
  }
  class MonitorTermico {
    + <<create>> MonitorTermico(SensorTemperaturaCelsius, double)
    + hayAlerta() : boolean
    + temperaturaActualCelsius() : double
  }
  class SensorFahrenheitLegado {
    + <<create>> SensorFahrenheitLegado(double)
    + obtenerFahrenheit() : double
  }
}
SensorTemperaturaCelsius <|.. AdaptadorSensorTemperatura
AdaptadorSensorTemperatura ..> SensorFahrenheitLegado
MonitorTermico ..> SensorTemperaturaCelsius
```

## Especificación

1. `SensorTemperaturaCelsius` (Target, interfaz):
   - `double leerCelsius()`
2. `SensorFahrenheitLegado` (Adaptee, clase ya provista):
   - `SensorFahrenheitLegado(double temperaturaFahrenheit)`
   - `double obtenerFahrenheit()`
3. `AdaptadorSensorTemperatura` (Adapter, implementa `SensorTemperaturaCelsius`):
   - Constructor `AdaptadorSensorTemperatura(SensorFahrenheitLegado legado)`.
   - `leerCelsius()`: convierte `(F - 32) * 5.0 / 9.0`.
4. `MonitorTermico` (Cliente):
   - Constructor `MonitorTermico(SensorTemperaturaCelsius sensor, double umbralAlertaCelsius)`.
   - `boolean hayAlerta()`: `true` si `sensor.leerCelsius() > umbralAlertaCelsius`.
   - `double temperaturaActualCelsius()`.
