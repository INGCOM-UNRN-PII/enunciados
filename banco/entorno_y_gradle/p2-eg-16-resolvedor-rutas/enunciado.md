# Resolvedor Seguro de Rutas de Recursos

Implementá en el paquete `ar.unrn` la clase `ResolvedorRutas` con los siguientes métodos estáticos:

- `public static Path resolverRecurso(Path base, String relativo)`
- `public static String extension(Path archivo)`

## Reglas
- `resolverRecurso(base, relativo)` normaliza `base` y resuelve `relativo` contra `base`.
- Si `base == null`, `relativo == null` o `relativo` está en blanco, lanza `IllegalArgumentException`.
- Si `relativo` es una ruta absoluta o, tras normalizar, escapa fuera de `base` (path traversal con `..`), debe lanzar `IllegalArgumentException`.
- `extension(archivo)` retorna la extensión en minúsculas sin el punto (por ejemplo `"txt"` para `datos/Prueba.TXT`), o `""` si no tiene extensión o termina en punto. Si `archivo == null`, lanza `IllegalArgumentException`.
