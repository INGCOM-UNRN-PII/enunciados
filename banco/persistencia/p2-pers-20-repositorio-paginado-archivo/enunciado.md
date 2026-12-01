# Repositorio de eventos con lectura paginada desde archivo

Implementá en `ar.unrn` un repositorio de líneas en archivo que permita agregar eventos y consultarlos de forma paginada sin cargar todas las líneas en memoria mediante `BufferedReader` / `Files.lines`.

## Especificación

1. `Pagina<T>` (record): `(int numeroPagina, int tamanioPagina, List<T> elementos, boolean tieneSiguiente)`.
2. `RepositorioEventosPaginado`:
   - Constructor `RepositorioEventosPaginado(Path archivo)`.
   - `void agregar(String evento)`: valida no nulo ni en blanco y lo escribe al final del archivo.
   - `Pagina<String> leerPagina(int numeroPagina, int tamanioPagina)`:
     - `numeroPagina >= 0`, `tamanioPagina >= 1` (si no, `IllegalArgumentException`).
     - Si el archivo no existe devuelve página vacía con `tieneSiguiente = false`.
     - Lee secuencialmente saltando `numeroPagina * tamanioPagina` líneas, toma hasta `tamanioPagina` y detecta si existe al menos una línea más para `tieneSiguiente`.
