# Objeto Valor `Fraccion`

Implementá `Fraccion` en `ar.unrn` manteniendo como invariante que:
1. El denominador siempre es positivo (`denominador > 0`). Si es negativo, el signo pasa al numerador. Si es `0`, lanzá `IllegalArgumentException`.
2. La fracción siempre se almacena en su forma **irreducible** (dividiendo por el MCD).

## Métodos
- `Fraccion(int numerador, int denominador)`
- `int numerador()`, `int denominador()`
- `Fraccion sumar(Fraccion otra)`, `Fraccion restar(Fraccion otra)`, `Fraccion multiplicar(Fraccion otra)`, `Fraccion dividir(Fraccion otra)` (en dividir, si `otra.numerador() == 0`, lanzá `IllegalArgumentException`).
- `equals` y `hashCode`.
