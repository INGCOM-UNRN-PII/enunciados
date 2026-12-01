# DIP — Servicio de mensajería masiva con política de reintentos

Implementá en `ar.unrn` un servicio de envío de campañas de mensajería desacoplado de la infraestructura de transporte, con soporte para reintentos ante fallos transitorios.

## Especificación

1. `CanalMensajeria` (interfaz): `boolean enviar(String destinatario, String mensaje)`.
2. `ResumenCampana` (record): `(int enviados, int fallidos)`.
3. `ServicioMensajeria`:
   - Constructor `ServicioMensajeria(CanalMensajeria canal, int maxIntentos)` (valida `maxIntentos >= 1`).
   - `ResumenCampana enviarCampana(List<String> destinatarios, String mensaje)`:
     - Valida `destinatarios != null` y `mensaje` no nulo ni en blanco.
     - Para cada destinatario no blanco intenta `canal.enviar(dest, mensaje)` hasta `maxIntentos` veces o hasta que devuelva `true`.
     - Si algún destinatario es nulo o blanco cuenta como fallido sin invocar al canal.
