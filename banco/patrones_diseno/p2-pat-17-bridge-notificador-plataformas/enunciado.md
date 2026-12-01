# Bridge — Alertas desacopladas de canales de envío

Aplicá el patrón **Bridge** en `ar.unrn` para variar independientemente la jerarquía de alertas (`AlertaSistema`) y la jerarquía de canales de envío (`CanalEnvio`).

## Especificación

1. `CanalEnvio` (implementor, interfaz):
   - `String despachar(String titulo, String cuerpo)`
2. Implementaciones de `CanalEnvio`:
   - `CanalEmail`: devuelve `"[EMAIL] " + titulo + ": " + cuerpo`
   - `CanalPush`: devuelve `"[PUSH] " + titulo + " - " + cuerpo`
3. `AlertaSistema` (abstracción abstracta):
   - Constructor protegido `AlertaSistema(CanalEnvio canal)`.
   - `abstract String enviar(String mensaje)`.
4. Subclases de `AlertaSistema`:
   - `AlertaInformativa`: invoca `canal.despachar("INFO", mensaje)`.
   - `AlertaUrgente`: invoca `canal.despachar("URGENTE", mensaje.toUpperCase())`.
