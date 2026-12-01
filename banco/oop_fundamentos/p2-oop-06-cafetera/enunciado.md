# Cafetera Automática

Implementá la clase `Cafetera` en `ar.unrn` que administre agua y granos de café para preparar distintos tipos de café.

## Requisitos
- Constructor `Cafetera(int capacidadAguaMl, int capacidadGranosG)`: ambos `> 0` (`IllegalArgumentException`). Inicia vacía (`0` ml, `0` g).
- `void cargarAgua(int ml)`: `ml > 0` (`IllegalArgumentException`). No supera `capacidadAguaMl` (si excede, se llena hasta el máximo o lanza `IllegalArgumentException`? Especificación: si `aguaActual + ml > capacidadAguaMl`, lanzá `IllegalStateException`).
- `void cargarGranos(int gramos)`: `gramos > 0` (`IllegalArgumentException`). Si `granosActual + gramos > capacidadGranosG`, lanzá `IllegalStateException`.
- `void servirEspresso()`: consume `50` ml de agua y `10` g de granos. Si no alcanza alguno, lanzá `IllegalStateException` sin consumir nada.
- `void servirLungo()`: consume `120` ml de agua y `15` g de granos. Si no alcanza alguno, lanzá `IllegalStateException` sin consumir nada.
- `void vaciar()`.
- `int aguaDisponibleMl()`, `int granosDisponiblesG()`, `int tazasServidas()`.
