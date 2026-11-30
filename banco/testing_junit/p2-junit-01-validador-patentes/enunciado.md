# Validador de Patentes Argentinas

Implementá en el paquete `ar.unrn` la clase `ValidadorPatentes` y diseñá una suite de pruebas JUnit 5 usando `@ParameterizedTest` (`@ValueSource` y `@CsvSource`).

## Requisitos
1. `public static String normalizar(String patente)`:
   - Si `patente` es `null` o está en blanco, lanzá `IllegalArgumentException`.
   - Eliminá espacios y guiones (`-`), y convertí a mayúsculas.
2. `public static boolean esValida(String patente)`:
   - Devuelve `true` si, tras normalizar, coincide con el formato anterior (`3 letras + 3 dígitos`, ej. `ABC123`) o Mercosur (`2 letras + 3 dígitos + 2 letras`, ej. `AA123BB`). Solo letras `A-Z` sin `Ñ`.
   - Si `patente` es `null` o está en blanco, devuelve `false` (no lanza excepción).
3. `public static String tipoPatente(String patente)`:
   - Si `esValida(patente)` es `false`, lanzá `IllegalArgumentException`.
   - Devuelve `"ANTERIOR"` o `"MERCOSUR"` según corresponda.
