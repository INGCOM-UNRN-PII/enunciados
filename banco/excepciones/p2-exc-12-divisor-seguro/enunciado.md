# División segura con excepción checked

Implementá en el paquete `ar.unrn`:

1. `DivisionPorCeroException` (checked, hereda de `Exception`).
2. `CalculadoraSegura` con:
   - `public static int dividir(int dividendo, int divisor) throws DivisionPorCeroException`
   - `public static int[] dividirTodos(int[] numeradores, int divisor) throws DivisionPorCeroException` (si `numeradores == null`, lanzá `IllegalArgumentException`).
