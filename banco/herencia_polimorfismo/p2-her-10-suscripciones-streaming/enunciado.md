# Planes de Suscripción Streaming

Implementá `PlanSuscripcion` (abstracta) con `double precioMensual()`, `int pantallasSimultaneas()`, `boolean incluye4K()`.
Subclases:
- `PlanBasico`: `$3000`, 1 pantalla, sin 4K.
- `PlanEstandar`: `$5500`, 2 pantallas, sin 4K.
- `PlanFamiliar(int perfilesExtra)`: base `$8000`, 4 pantallas + `perfilesExtra` (`0 <= perfilesExtra <= 3`), con 4K; cada perfil extra suma `$1000` al precio mensual.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class PlanBasico {
    + precioMensual() : double
    + pantallasSimultaneas() : int
    + incluye4K() : boolean
  }
  class PlanEstandar {
    + precioMensual() : double
    + pantallasSimultaneas() : int
    + incluye4K() : boolean
  }
  class PlanFamiliar {
    + <<create>> PlanFamiliar(int)
    + precioMensual() : double
    + pantallasSimultaneas() : int
    + incluye4K() : boolean
  }
  abstract class PlanSuscripcion {
    + {abstract} precioMensual() : double
    + {abstract} pantallasSimultaneas() : int
    + {abstract} incluye4K() : boolean
  }
}
PlanSuscripcion <|-- PlanBasico
PlanSuscripcion <|-- PlanEstandar
PlanSuscripcion <|-- PlanFamiliar
```
