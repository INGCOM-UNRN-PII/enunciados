# Gestor de socios con repositorio en memoria y tests @Nested

Implementá en el paquete `ar.unrn`:

1. `Socio` (inmutable): `String dni()`, `String nombre()`, `boolean activo()`.
2. `RepositorioSocios` (interfaz ya provista):
   - `Optional<Socio> buscarPorDni(String dni);`
   - `void guardar(Socio socio);`
3. `GestorSocios`:
   - Constructor `public GestorSocios(RepositorioSocios repo)` (`repo == null` -> `IllegalArgumentException`).
   - `public Socio registrar(String dni, String nombre)`:
     - Valida `dni` y `nombre` no vacíos (`IllegalArgumentException`).
     - Si ya existe un socio con ese `dni`, lanza `IllegalStateException`.
     - Crea `Socio(dni, nombre, true)`, lo guarda y lo devuelve.
   - `public void darDeBaja(String dni)`:
     - Busca por `dni`; si no existe, lanza `NoSuchElementException`.
     - Si ya estaba inactivo (`!activo`), lanza `IllegalStateException`.
     - Guarda una nueva instancia con `activo = false`.
   - `public boolean estaActivo(String dni)`: devuelve `true` solo si existe y está activo.
