# Validador y Formateador de CUIT

Implementá en el paquete `ar.unrn` la clase `ValidadorCuit` con:
- `public static boolean esCuitValido(String cuit)`
- `public static String formatearCuit(String cuit)`

## Reglas
- Acepta CUIT como 11 dígitos continuos (`"20123456786"`) o con guiones (`"20-12345678-6"`). Si es `null` o no tiene exactamente uno de esos formatos, `esCuitValido` retorna `false`.
- Algoritmo módulo 11 (AFIP): multiplicadores `[5, 4, 3, 2, 7, 6, 5, 4, 3, 2]` sobre los primeros 10 dígitos. `resto = suma % 11`; `dv = 11 - resto` (si `dv == 11`, `dv = 0`; si `dv == 10`, `dv = 9`). Debe coincidir con el dígito 11.
- `formatearCuit(cuit)`: si el CUIT es válido, retorna `"XX-XXXXXXXX-X"`; si no, lanza `IllegalArgumentException`.
