# Calculadora por argumentos de consola

Implementá en el paquete `ar.unrn` la clase `CalculadoraArgs` con el método estático:

- `public static int evaluar(String[] args)`

## Reglas
- `args` debe tener exactamente 3 elementos: `<entero1> <operador> <entero2>`.
- Operadores válidos: `"+"`, `"-"`, `"*"`, `"/"` (división entera).
- Si `args` es `null` o no tiene longitud 3, lanzá `IllegalArgumentException`.
- Si los operandos no son enteros válidos, lanzá `IllegalArgumentException`.
- Si el operador es desconocido o se intenta dividir por `0`, lanzá `IllegalArgumentException`.
