# Adapter — Adaptación de sensor legado en Fahrenheit a Celsius

Tenés un monitor térmico que trabaja exclusivamente en grados Celsius (`SensorTemperaturaCelsius`), pero debés integrar un sensor legado (`SensorFahrenheitLegado`) que no podés modificar. Aplicá el patrón **Adapter** en `ar.unrn`.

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
