# Escritura y lectura CSV con campos con comas y comillas

Implementá en el paquete `ar.unrn` la clase `CsvCodec` que soporte escapado de comas y comillas dobles según RFC 4180 básico (sin saltos de línea embebidos):

- `public String formatearFila(List<String> campos)`: si un campo contiene `,` o `"`, se encierra entre comillas dobles `"` y cada `"` interno se duplica como `""`.
- `public List<String> parsearFila(String linea)`: parsea una línea respetando campos entrecomillados y comillas duplicadas `""`. Si hay comillas sin cerrar o mal ubicadas, lanza `IllegalArgumentException`.
- `public void escribirTabla(Path archivo, List<List<String>> filas)`
- `public List<List<String>> leerTabla(Path archivo)`: si el archivo no existe, retorna lista vacía.
