# Factory Method — Creador de canales de notificación

Implementá el patrón **Factory Method** en `ar.unrn` para desacoplar el envío de alertas de la instanciación concreta del canal.

## Especificación

1. `Notificacion` (interfaz):
   - `String enviar(String destino, String mensaje)`
2. Productos concretos:
   - `NotificacionEmail`: devuelve `"[EMAIL a " + destino + "] " + mensaje`.
   - `NotificacionSms`: devuelve `"[SMS a " + destino + "] " + mensaje`.
   - `NotificacionPush`: devuelve `"[PUSH a " + destino + "] " + mensaje`.
3. `CreadorNotificacion` (clase abstracta):
   - `protected abstract Notificacion crearNotificacion();`
   - `public String enviarAlerta(String destino, String mensaje)`: valida que `destino` y `mensaje` no sean nulos ni en blanco (`IllegalArgumentException`), crea la notificación vía `crearNotificacion()` y retorna `notificacion.enviar(destino, mensaje)`.
4. Creadores concretos:
   - `CreadorEmail`, `CreadorSms`, `CreadorPush`.
