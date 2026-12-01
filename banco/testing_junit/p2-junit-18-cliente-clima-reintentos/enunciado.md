# Servicio de clima con cliente HTTP simulado y reintentos

Implementá en el paquete `ar.unrn`:

1. `ClienteHttp` (interfaz ya provista): `String get(String url) throws IOException;`.
2. `ClimaException` (checked, hereda de `Exception`).
3. `ServicioClima`:
   - Constructor `public ServicioClima(ClienteHttp http, int maxReintentos)`: `http != null`, `maxReintentos >= 1` (`IllegalArgumentException`).
   - `public double obtenerTemperatura(String ciudad) throws ClimaException`:
     - Si `ciudad == null || ciudad.isBlank()`, lanza `IllegalArgumentException`.
     - Consulta `"https://api.clima.local/" + ciudad.trim()`.
     - Reintenta hasta `maxReintentos` veces si `http.get` lanza `IOException`. Si agota los intentos, lanza `ClimaException` preservando la última `IOException` como causa.
     - La respuesta esperada tiene formato `"TEMP:<numero>"` (ej. `"TEMP:23.5"`). Si el formato es inválido o el número no es parseable, lanza `ClimaException` sin reintentar.
