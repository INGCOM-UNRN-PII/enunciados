# Central de Alarma con Sensores

Implementá la interfaz `Sensor` (`String id();`, `boolean enAlerta();`) en `ar.unrn`:
- `SensorTemperatura(String id, double umbralMaximo)`: `actualizarLectura(double temp)`, alerta si `lectura > umbralMaximo`.
- `SensorPuerta(String id)`: `abrir()`, `cerrar()`, alerta si está abierta.
- `CentralAlarma`: `agregarSensor(Sensor s)`, `List<String> idsEnAlerta()`, `boolean hayAlerta()`.
