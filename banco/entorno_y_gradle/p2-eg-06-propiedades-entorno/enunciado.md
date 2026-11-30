# Resolución de propiedades de entorno

Implementá en el paquete `ar.unrn` la clase `ConfiguracionEntorno` con:

- `public static int resolverPuerto(String valorPropiedad, int puertoPorDefecto)`
- `public static boolean esModoProduccion(String perfil)`

## Reglas
- `resolverPuerto`:
  - `puertoPorDefecto` debe estar en `[1, 65535]`; si no, lanzá `IllegalArgumentException`.
  - Si `valorPropiedad` es `null` o está en blanco, retorná `puertoPorDefecto`.
  - Si no es un entero válido o está fuera de `[1, 65535]`, lanzá `IllegalArgumentException`.
- `esModoProduccion`:
  - Retorna `true` únicamente si `perfil` (sin espacios extremos, ignorando mayúsculas/minúsculas) es `"prod"` o `"produccion"`.
