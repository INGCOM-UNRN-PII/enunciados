# Lector y escritor de archivos de configuración INI

Implementá en el paquete `ar.unrn` la clase `ArchivoINI` para leer, consultar, modificar y guardar archivos `.ini` organizados por secciones (`[seccion]`) y pares `clave=valor`.

## Requisitos

- `public void cargar(Path archivo)`: lee el archivo. Ignora líneas en blanco y comentarios que comienzan con `#` o `;`. Lanza `IllegalArgumentException` si el archivo no existe o si una línea `clave=valor` aparece fuera de toda sección o sin `=`.
- `public void guardar(Path archivo)`: escribe todas las secciones y sus pares `clave=valor`.
- `public void establecer(String seccion, String clave, String valor)`
- `public Optional<String> obtener(String seccion, String clave)`
- `public Set<String> clavesDeSeccion(String seccion)`: devuelve un `Set` inmutable (vacío si la sección no existe).
