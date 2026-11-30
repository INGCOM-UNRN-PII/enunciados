# Ejecutor con reintentos y causa final

Implementá en el paquete `ar.unrn`:

1. `OperacionFallible<T>` (interfaz funcional): `T ejecutar() throws Exception;`.
2. `ReintentosAgotadosException` (checked) con `intentosRealizados()` y causa (`getCause()`).
3. `EjecutorConReintentos`:
   - `public static <T> T ejecutar(OperacionFallible<T> operacion, int maxIntentos) throws ReintentosAgotadosException`
   - Si `operacion == null` o `maxIntentos <= 0`, lanzá `IllegalArgumentException`.
   - Ejecuta hasta `maxIntentos` veces. Si tiene éxito en algún intento, retorna el resultado. Si todos fallan, lanza `ReintentosAgotadosException` con `maxIntentos` y la **última excepción capturada como causa**.
