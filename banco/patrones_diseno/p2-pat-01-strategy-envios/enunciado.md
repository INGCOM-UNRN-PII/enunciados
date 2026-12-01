# Strategy — Cálculo dinámico de tarifas de envío

Implementá el patrón **Strategy** en `ar.unrn` para calcular el costo de envío de un paquete pudiendo cambiar la estrategia en tiempo de ejecución.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EstrategiaEnvio {
    + calcularCosto(Paquete) : double
  }
  class CalculadoraEnvio {
    + <<create>> CalculadoraEnvio(EstrategiaEnvio)
    + cambiarEstrategia(EstrategiaEnvio) : void
    + calcular(Paquete) : double
  }
  class EnvioEstandar {
    + calcularCosto(Paquete) : double
  }
  class EnvioExpres {
    + calcularCosto(Paquete) : double
  }
  class EnvioGratisPorMonto {
    + <<create>> EnvioGratisPorMonto(double, EstrategiaEnvio)
    + calcularCosto(Paquete) : double
  }
  class Paquete <<record>>
}
EstrategiaEnvio <|.. EnvioEstandar
EstrategiaEnvio <|.. EnvioExpres
EstrategiaEnvio <|.. EnvioGratisPorMonto
CalculadoraEnvio ..> EstrategiaEnvio
CalculadoraEnvio ..> Paquete
EnvioEstandar ..> Paquete
EnvioExpres ..> Paquete
EnvioGratisPorMonto ..> Paquete
EstrategiaEnvio ..> Paquete
```

## Especificación

1. `Paquete` (record): `(double pesoKg, double distanciaKm, double valorDeclarado)`.
   - Validación: `pesoKg > 0`, `distanciaKm >= 0`, `valorDeclarado >= 0`.
2. `EstrategiaEnvio` (interfaz):
   - `double calcularCosto(Paquete paquete)`
3. Estrategias concretas:
   - `EnvioEstandar`: `100.0 + pesoKg * 20.0 + distanciaKm * 2.0`.
   - `EnvioExpres`: `250.0 + pesoKg * 35.0 + distanciaKm * 4.5`.
   - `EnvioGratisPorMonto(double montoMinimo, EstrategiaEnvio respaldo)`: si `valorDeclarado >= montoMinimo` devuelve `0.0`; caso contrario delega en `respaldo.calcularCosto(paquete)`.
4. `CalculadoraEnvio` (contexto):
   - Constructor `CalculadoraEnvio(EstrategiaEnvio estrategiaInicial)`.
   - `void cambiarEstrategia(EstrategiaEnvio nueva)`.
   - `double calcular(Paquete paquete)`.
