# DIP — Abstracción de reloj del sistema para cuotas y vencimientos

Llamar directamente a `LocalDate.now()` dentro de la lógica de negocio acopla el dominio al reloj del sistema y vuelve frágiles los tests. Invertí esa dependencia en `ar.unrn`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface Reloj {
    + hoy() : LocalDate
  }
  class Cuota {
    + <<create>> Cuota(String, double, LocalDate)
    + id() : String
    + monto() : double
    + fechaVencimiento() : LocalDate
  }
  class GestorVencimientos {
    + <<create>> GestorVencimientos(Reloj)
    + estaVencida(Cuota) : boolean
    + calcularMontoConRecargo(Cuota, double) : double
    + filtrarVencidas(List<Cuota>) : List<Cuota>
  }
  class RelojFijo {
    + <<create>> RelojFijo(LocalDate)
    + avanzarDias(int) : void
    + hoy() : LocalDate
  }
}
Reloj <|.. RelojFijo
GestorVencimientos ..> Cuota
GestorVencimientos ..> Reloj
```

## Especificación

1. `Reloj` (interfaz):
   - `LocalDate hoy()`

2. `RelojFijo` (implementa `Reloj`):
   - `RelojFijo(LocalDate fechaInicial)`
   - `void avanzarDias(int dias)` (`dias >= 0`)
   - `LocalDate hoy()`

3. `Cuota` (clase):
   - `Cuota(String id, double monto, LocalDate fechaVencimiento)`
   - Getters: `id()`, `monto()`, `fechaVencimiento()`.

4. `GestorVencimientos` (clase):
   - Constructor `GestorVencimientos(Reloj reloj)`.
   - `boolean estaVencida(Cuota cuota)`: `true` si `reloj.hoy().isAfter(cuota.fechaVencimiento())`.
   - `double calcularMontoConRecargo(Cuota cuota, double tasaDiaria)`: si no está vencida devuelve `cuota.monto()`; si está vencida, suma `cuota.monto() * tasaDiaria * diasDeAtraso` (usando `ChronoUnit.DAYS.between`).
   - `List<Cuota> filtrarVencidas(List<Cuota> cuotas)`.
