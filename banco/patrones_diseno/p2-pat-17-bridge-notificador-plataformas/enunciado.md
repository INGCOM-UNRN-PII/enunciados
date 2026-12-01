# Bridge — Alertas desacopladas de canales de envío

Aplicá el patrón **Bridge** en `ar.unrn` para variar independientemente la jerarquía de alertas (`AlertaSistema`) y la jerarquía de canales de envío (`CanalEnvio`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CanalEnvio {
    + despachar(String, String) : String
  }
  class AlertaInformativa {
    + <<create>> AlertaInformativa(CanalEnvio)
    + enviar(String) : String
  }
  abstract class AlertaSistema {
    + <<create>> AlertaSistema(CanalEnvio)
    + {abstract} enviar(String) : String
  }
  class AlertaUrgente {
    + <<create>> AlertaUrgente(CanalEnvio)
    + enviar(String) : String
  }
  class CanalEmail {
    + despachar(String, String) : String
  }
  class CanalPush {
    + despachar(String, String) : String
  }
}
AlertaSistema <|-- AlertaInformativa
AlertaSistema <|-- AlertaUrgente
CanalEnvio <|.. CanalEmail
CanalEnvio <|.. CanalPush
AlertaInformativa ..> CanalEnvio
AlertaSistema ..> CanalEnvio
AlertaUrgente ..> CanalEnvio
```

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
