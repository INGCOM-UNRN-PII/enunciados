# Notificaciones con Método Plantilla

Implementá `Notificacion` (abstracta) en `ar.unrn` con el método plantilla `final String enviar(String destinatario, String mensaje)`:
1. Valida que `destinatario` y `mensaje` no sean nulos ni vacíos (`IllegalArgumentException`).
2. Formatea el mensaje usando el método abstracto `protected abstract String formatear(String destinatario, String mensaje);`.
3. Delega la transmisión en `protected abstract String transmitir(String payload);` y devuelve el resultado.

Subclases:
- `NotificacionEmail`: formatea `"EMAIL a <dest>: <msg>"` y transmite `"[SMTP] " + payload`.
- `NotificacionSms`: si `mensaje.length() > 160` lanzá `IllegalArgumentException` en `formatear`; formatea `"SMS a <dest>: <msg>"` y transmite `"[GSM] " + payload`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  abstract class Notificacion {
    + enviar(String, String) : String
  }
  class NotificacionEmail
  class NotificacionSms
}
Notificacion <|-- NotificacionEmail
Notificacion <|-- NotificacionSms
```
