# Diagnóstico de sistema operativo y memoria JVM

Implementá en el paquete `ar.unrn` la clase `InfoEntorno` con:

- `public static String clasificarSistemaOperativo(String osName)`
- `public static int porcentajeMemoriaUsada(long bytesLibres, long bytesTotales)`

## Reglas
- `clasificarSistemaOperativo`:
  - Si `osName` es `null`, retorna `"OTRO"`.
  - Si contiene `"win"` (case-insensitive) -> `"WINDOWS"`.
  - Si contiene `"mac"` o `"darwin"` -> `"MACOS"`.
  - Si contiene `"nux"` o `"nix"` o `"linux"` -> `"LINUX"`.
  - En cualquier otro caso -> `"OTRO"`.
- `porcentajeMemoriaUsada`:
  - `bytesTotales` debe ser `> 0` y `0 <= bytesLibres <= bytesTotales`; si no, lanzá `IllegalArgumentException`.
  - Retorna el porcentaje entero truncado de memoria usada: `((bytesTotales - bytesLibres) * 100) / bytesTotales`.
