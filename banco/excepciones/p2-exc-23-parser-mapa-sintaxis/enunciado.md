# Parser estricto de diccionario con reporte de posición de error

Implementá en el paquete `ar.unrn`:

1. `SintaxisException` (checked, hereda de `Exception`):
   - Constructor `(int posicion, String mensaje)`.
   - Getter `public int posicion()`.
2. `ParserDiccionario`:
   - `public Map<String, String> parsear(String texto) throws SintaxisException`:
     - Formato válido: `{clave1=valor1, clave2=valor2}` (permite espacios alrededor de llaves, comas y `=`, y `{}` vacío).
     - Reglas de error con `SintaxisException`:
       - `texto == null || texto.isBlank()` -> posición `0`.
       - No empieza con `{` (tras espacios iniciales) -> posición del primer carácter no blanco.
       - No termina con `}` -> posición `texto.length() - 1`.
       - Algún par sin exactamente un `=` o con clave/valor vacío -> posición del inicio del par inválido.
       - Claves duplicadas -> posición del par duplicado.
