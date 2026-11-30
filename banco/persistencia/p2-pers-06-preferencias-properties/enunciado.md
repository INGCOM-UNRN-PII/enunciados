# Gestor tipado de preferencias sobre archivo Properties

Implementá en el paquete `ar.unrn` la clase `GestorPreferencias` respaldada por un archivo `.properties` (`java.util.Properties`).

## Requisitos

- `public GestorPreferencias(Path archivo)`: si el archivo existe, lo carga automáticamente en UTF-8; si no existe, inicia vacío.
- `public void establecer(String clave, String valor)`
- `public String obtenerTexto(String clave, String valorDefecto)`
- `public int obtenerEntero(String clave, int valorDefecto)`: si no existe, devuelve `valorDefecto`; si existe pero no es un entero válido, lanza `IllegalStateException`.
- `public boolean obtenerBooleano(String clave, boolean valorDefecto)`
- `public void guardar()`: persiste las preferencias en `archivo` en UTF-8.
- `public void recargar()`: vuelve a leer desde `archivo` (si existe), descartando cambios no guardados.
