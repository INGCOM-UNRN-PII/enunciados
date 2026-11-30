# Traducción de excepciones entre capas

Implementá en el paquete `ar.unrn`:

1. `RepositorioDatos` (interfaz ya provista): `String obtenerDato(String id) throws IOException;`.
2. `AccesoDatosException` (unchecked, hereda de `RuntimeException`) con constructor `(String mensaje, Throwable causa)`.
3. `ServicioUsuarios` con:
   - Constructor `public ServicioUsuarios(RepositorioDatos repositorio)` (`repositorio == null` -> `IllegalArgumentException`).
   - `public int leerEdad(String id)`: llama a `repositorio.obtenerDato(id)`. Si `obtenerDato` lanza `IOException`, o si el dato devuelto no es un entero válido (`NumberFormatException`), debe capturarla y lanzar `AccesoDatosException` preservando la causa original (`getCause()`). Si el dato es nulo o la edad resultante es `< 0`, lanzá `AccesoDatosException` sin necesidad de causa.
