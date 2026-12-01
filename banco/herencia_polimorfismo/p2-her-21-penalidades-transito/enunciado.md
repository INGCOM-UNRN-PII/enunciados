# Penalidades de Tránsito e Historial de Conductor

Implementá `Infraccion` (abstracta), sus subclases y `HistorialConductor` en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class EstacionamientoProhibido {
    + <<create>> EstacionamientoProhibido(String, LocalDate)
    + calcularMultaCentavos() : long
    + puntosDescontados() : int
  }
  class ExcesoVelocidad {
    + <<create>> ExcesoVelocidad(String, LocalDate, int)
    + calcularMultaCentavos() : long
    + puntosDescontados() : int
  }
  class HistorialConductor {
    + <<create>> HistorialConductor(String)
    + registrarInfraccion(Infraccion) : void
    + totalMultasCentavos() : long
    + totalPuntosDescontados() : int
    + licenciaSuspendida() : boolean
  }
  abstract class Infraccion {
    + <<create>> Infraccion(String, LocalDate)
    + {abstract} calcularMultaCentavos() : long
    + {abstract} puntosDescontados() : int
    + patente() : String
    + fecha() : LocalDate
  }
  class SemaforoRojo {
    + <<create>> SemaforoRojo(String, LocalDate)
    + calcularMultaCentavos() : long
    + puntosDescontados() : int
  }
}
Infraccion <|-- EstacionamientoProhibido
Infraccion <|-- ExcesoVelocidad
Infraccion <|-- SemaforoRojo
HistorialConductor ..> Infraccion
```

## Requisitos
- Clase abstracta `Infraccion(String patente, LocalDate fecha)`:
  - `patente` no nula ni en blanco, `fecha != null` (`IllegalArgumentException`).
  - `public abstract long calcularMultaCentavos();`
  - `public abstract int puntosDescontados();`
- Subclases:
  - `ExcesoVelocidad(String patente, LocalDate fecha, int kmExcedidos)`: `kmExcedidos > 0` (`IllegalArgumentException`). Multa: `kmExcedidos * 1500`. Puntos: si `kmExcedidos > 30` descuenta `8`; si no, `4`.
  - `EstacionamientoProhibido(String patente, LocalDate fecha)`: Multa `12000`, puntos `2`.
  - `SemaforoRojo(String patente, LocalDate fecha)`: Multa `45000`, puntos `10`.
- `HistorialConductor(String nombre)`:
  - `void registrarInfraccion(Infraccion infraccion)` (`infraccion != null`).
  - `long totalMultasCentavos()`.
  - `int totalPuntosDescontados()`.
  - `boolean licenciaSuspendida()`: `true` si `totalPuntosDescontados() >= 20`.
