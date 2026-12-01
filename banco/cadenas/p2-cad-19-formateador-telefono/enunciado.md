# Normalizador de Teléfonos

Implementá en el paquete `ar.unrn` la clase `FormateadorTelefono` con:
- `public static boolean esValido(String raw)`
- `public static String normalizar(String raw)`

## Reglas
- Limpiá espacios, guiones `-` y paréntesis `(` `)`. Solo se permite opcionalmente un `+` al inicio; cualquier otro carácter no numérico invalida la entrada.
- Si empieza con `+549`, se toma el número nacional de 10 dígitos siguiente.
- Si empieza con `+54` (sin `9`), `549`, `54` o `0`, se remueve ese prefijo; si quedan 10 dígitos nacionales, es válido.
- Si directamente tiene 10 dígitos nacionales (sin prefijo país/0), también es válido.
- `normalizar(raw)` retorna `"+54 9 <10 dígitos>"` (por ejemplo `"+54 9 2920123456"`). Si no es válido, lanza `IllegalArgumentException`.
