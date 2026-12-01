# LSP — Jerarquía de suscripciones de streaming

Modelá en `ar.unrn` una jerarquía de suscripciones que respete el Principio de Sustitución de Liskov (LSP): cualquier subtipo debe poder usarse donde se espera `PlanSuscripcion` sin violar sus precondiciones ni postcondiciones.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class GestorSuscripciones {
    + sumarCostoAnual(List<PlanSuscripcion>) : double
    + filtrarCompatibles(List<PlanSuscripcion>, int) : List<PlanSuscripcion>
  }
  class PlanBasico {
    + <<create>> PlanBasico(double)
    + calcularCostoAnual() : double
  }
  class PlanFamiliar {
    + <<create>> PlanFamiliar(double, int)
    + calcularCostoAnual() : double
  }
  abstract class PlanSuscripcion {
    + <<create>> PlanSuscripcion(String, double, int)
    + nombre() : String
    + precioMensual() : double
    + maxPantallas() : int
    + permiteReproduccionSimultanea(int) : boolean
    + {abstract} calcularCostoAnual() : double
  }
}
PlanSuscripcion <|-- PlanBasico
PlanSuscripcion <|-- PlanFamiliar
GestorSuscripciones ..> PlanSuscripcion
```

## Especificación

1. `PlanSuscripcion` (clase abstracta):
   - Constructor protegido `PlanSuscripcion(String nombre, double precioMensual, int maxPantallas)`. Valida `nombre` no blanco, `precioMensual >= 0`, `maxPantallas >= 1`.
   - Métodos: `String nombre()`, `double precioMensual()`, `int maxPantallas()`, `boolean permiteReproduccionSimultanea(int pantallasActivas)` (devuelve `pantallasActivas >= 1 && pantallasActivas <= maxPantallas()`), `abstract double calcularCostoAnual()`.
2. `PlanBasico` (extiende `PlanSuscripcion`):
   - Constructor `PlanBasico(double precioMensual)`: nombre `"Básico"`, `maxPantallas = 1`.
   - `calcularCostoAnual()`: `precioMensual() * 12`.
3. `PlanFamiliar` (extiende `PlanSuscripcion`):
   - Constructor `PlanFamiliar(double precioMensual, int maxPantallas)`: nombre `"Familiar"`, valida `maxPantallas >= 2`.
   - `calcularCostoAnual()`: `precioMensual() * 12 * 0.85` (15% de descuento anual).
4. `GestorSuscripciones`:
   - `double sumarCostoAnual(List<PlanSuscripcion> planes)`: suma `calcularCostoAnual()` de todos los planes sin hacer `instanceof`.
   - `List<PlanSuscripcion> filtrarCompatibles(List<PlanSuscripcion> planes, int pantallasRequeridas)`: devuelve los planes que permiten `pantallasRequeridas`.
