# DIP — Servicio de mensajería masiva con política de reintentos

Implementá en `ar.unrn` un servicio de envío de campañas de mensajería desacoplado de la infraestructura de transporte, con soporte para reintentos ante fallos transitorios.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CanalMensajeria {
    + enviar(String, String) : boolean
  }
  class ResumenCampana <<record>>
  class ServicioMensajeria {
    + <<create>> ServicioMensajeria(CanalMensajeria, int)
    + enviarCampana(List<String>, String) : ResumenCampana
  }
}
ServicioMensajeria ..> CanalMensajeria
ServicioMensajeria ..> ResumenCampana
```

## Especificación

1. `CanalMensajeria` (interfaz): `boolean enviar(String destinatario, String mensaje)`.
2. `ResumenCampana` (record): `(int enviados, int fallidos)`.
3. `ServicioMensajeria`:
   - Constructor `ServicioMensajeria(CanalMensajeria canal, int maxIntentos)` (valida `maxIntentos >= 1`).
   - `ResumenCampana enviarCampana(List<String> destinatarios, String mensaje)`:
     - Valida `destinatarios != null` y `mensaje` no nulo ni en blanco.
     - Para cada destinatario no blanco intenta `canal.enviar(dest, mensaje)` hasta `maxIntentos` veces o hasta que devuelva `true`.
     - Si algún destinatario es nulo o blanco cuenta como fallido sin invocar al canal.
