# Saludo desde argumentos de línea de comandos

Implementá en el paquete `ar.unrn` la clase `SaludoCli` con el método estático:

- `public static String formatearSaludo(String[] args)`

## Reglas
- Si `args` es `null`, tiene longitud `0`, o `args[0]` es `null` o está en blanco (`isBlank()`), debe retornar `"Hola, mundo!"`.
- En caso contrario, debe tomar `args[0].trim()` y retornar `"Hola, <nombre>!"`.
- Además, incluí un método `main(String[] args)` que imprima el resultado por consola.
