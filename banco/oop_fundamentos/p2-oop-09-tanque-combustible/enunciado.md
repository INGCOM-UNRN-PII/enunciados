# Tanque de Combustible

Implementá la clase `TanqueCombustible` en `ar.unrn` que controle carga, consumo por kilómetro y autonomía restante.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class TanqueCombustible {
    + <<create>> TanqueCombustible(double, double)
    + cargar(double) : double
    + recorrer(double) : void
    + nivelActual() : double
    + autonomiaRestanteKm() : double
    + porcentajeLlenado() : double
  }
}
```

## Requisitos
- Constructor `TanqueCombustible(double capacidadLitros, double consumoLitrosCada100Km)`:
  - Ambos `> 0` (`IllegalArgumentException`). Inicia vacío (`0.0` litros).
- `double cargar(double litros)`: `litros > 0` (`IllegalArgumentException`). Carga hasta `capacidadLitros` y retorna el excedente no cargado (`0.0` si entró todo).
- `void recorrer(double kilometros)`: `kilometros > 0` (`IllegalArgumentException`). Calcula `necesario = (kilometros / 100.0) * consumoLitrosCada100Km`. Si `necesario > nivelActual()`, lanzá `IllegalStateException` sin consumir.
- `double nivelActual()`, `double autonomiaRestanteKm()`, `double porcentajeLlenado()`.
