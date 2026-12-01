# Ejecutor con fallback y preservación de errores previos

Implementá en el paquete `ar.unrn`:

1. `EjecucionFallidaException` (checked, hereda de `Exception`).
2. `ProveedorServicio` (interfaz funcional ya provista): `String ejecutar(String solicitud) throws EjecucionFallidaException;`.
3. `EjecutorConFallback`:
   - Constructor `public EjecutorConFallback(List<ProveedorServicio> proveedores)`: requiere lista no nula, no vacía y sin elementos nulos (`IllegalArgumentException`).
   - `public String ejecutar(String solicitud) throws EjecucionFallidaException`:
     - Si `solicitud == null`, lanza `IllegalArgumentException`.
     - Intenta ejecutar los proveedores en orden y devuelve el resultado del primero que no lance `EjecucionFallidaException`.
     - Si todos fallan, lanza la excepción del último proveedor habiendo adjuntado las excepciones anteriores mediante `addSuppressed` en orden de ocurrencia.
