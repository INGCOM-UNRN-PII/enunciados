# Factory Method — Creador de canales de notificación

Implementá el patrón **Factory Method** en `ar.unrn` para desacoplar el envío de alertas de la instanciación concreta del canal.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Notificacion {
    + enviar(String, String) : String
  }
  class CreadorEmail
  abstract class CreadorNotificacion {
    + enviarAlerta(String, String) : String
  }
  class CreadorPush
  class CreadorSms
  class NotificacionEmail {
    + enviar(String, String) : String
  }
  class NotificacionPush {
    + enviar(String, String) : String
  }
  class NotificacionSms {
    + enviar(String, String) : String
  }
}
CreadorNotificacion <|-- CreadorEmail
CreadorNotificacion <|-- CreadorPush
CreadorNotificacion <|-- CreadorSms
Notificacion <|.. NotificacionEmail
Notificacion <|.. NotificacionPush
Notificacion <|.. NotificacionSms
```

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
