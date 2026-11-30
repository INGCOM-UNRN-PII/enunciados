# Registro de eventos append-only en archivo de texto

Implementá en el paquete `ar.unrn`:

- `public record EventoLog(Instant fecha, String tipo, String mensaje)`
- `RegistroEventos`:
  - `public RegistroEventos(Path archivo)`
  - `public void registrar(String tipo, String mensaje)`: agrega una línea al final del archivo (`CREATE, APPEND`) con formato `ISO8601|TIPO|MENSAJE`. Valida que `tipo` y `mensaje` no sean nulos/en blanco ni contengan `|` o saltos de línea.
  - `public List<EventoLog> leerTodos()`: lee todos los eventos registrados (lista vacía si el archivo no existe).
  - `public List<EventoLog> filtrarPorTipo(String tipo)`
  - `public int cantidadEventos()`
