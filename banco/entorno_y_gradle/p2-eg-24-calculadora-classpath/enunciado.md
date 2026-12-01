# Constructor de Classpath

Implementá en el paquete `ar.unrn` la clase `CalculadoraClasspath` con:
- `public static String construir(List<String> entradas, String separador)`
- `public static List<String> dividir(String classpath, String separador)`

## Reglas
- `construir`: recibe una lista de rutas, elimina espacios extremos de cada una, deduplica preservando el orden de aparición, y las une usando `separador`. Si `entradas == null`, `separador == null` o `separador.isEmpty()`, o alguna entrada es nula o en blanco, lanza `IllegalArgumentException`.
- `dividir`: separa `classpath` por `separador` (literalmente, sin interpretarlo como regex), descarta segmentos vacíos y deduplica preservando el orden. Si `classpath == null`, `separador == null` o `separador.isEmpty()`, lanza `IllegalArgumentException`.
