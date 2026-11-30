# Extractor de texto limpio de bloques Javadoc

Implementá en el paquete `ar.unrn` la clase `ExtractorJavadoc` con:

- `public static String limpiarComentario(String bloqueJavadoc)`

## Reglas
- Si `bloqueJavadoc` es `null` o no contiene `/**` y `*/` en orden válido, lanzá `IllegalArgumentException`.
- Extraé el contenido entre `/**` y `*/`, separá por líneas, quitá espacios extremos de cada línea, quitá un `*` inicial si la línea comienza con `*`, y volvé a quitar espacios extremos.
- Descartá líneas que queden vacías y uní las restantes con `"
"`.
