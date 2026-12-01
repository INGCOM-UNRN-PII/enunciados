# Series Armónica y de Leibniz

Implementá en el paquete `ar.unrn` la clase `SeriesNumericas` con:
- `public static double sumaArmonica(int n)`
- `public static double aproximarPiLeibniz(int terminos)`

## Reglas
- Si `n <= 0` o `terminos <= 0`, lanza `IllegalArgumentException`.
- `sumaArmonica(n)` calcula $\sum_{k=1}^{n} \frac{1}{k}$.
- `aproximarPiLeibniz(terminos)` calcula $4 \sum_{k=0}^{terminos-1} \frac{(-1)^k}{2k+1}$.
