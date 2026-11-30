# Almacén clave-valor en archivo con índice en memoria

Implementá en el paquete `ar.unrn` la clase `AlmacenClaveValor` (inspirado en Bitcask): un log append-only en disco respaldado por `RandomAccessFile` y un índice en memoria `Map<String, Long>` que apunta al offset en bytes de cada clave vigente.

## Requisitos

- `public AlmacenClaveValor(Path archivo)`: si `archivo` ya existe, reconstruye el índice en memoria recorriendo las entradas registradas.
- `public void poner(String clave, String valor)`: agrega un registro al final del archivo y actualiza el índice en memoria. Lanza `IllegalArgumentException` si `clave` o `valor` son nulos o `clave.isBlank()`.
- `public Optional<String> obtener(String clave)`: busca el offset en el índice en memoria y lee el valor directamente desde esa posición del archivo.
- `public boolean eliminar(String clave)`: registra un marcador de borrado (tombstone) en el archivo y remueve la clave del índice.
- `public int tamanio()`: cantidad de claves vigentes.
