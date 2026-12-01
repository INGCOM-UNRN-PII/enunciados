# Liquidación de Sueldos

Implementá en `ar.unrn` la clase abstracta `Empleado` (`nombre`, `legajo`, `double calcularSueldo()`) y tres subclases:
- `EmpleadoEfectivo(String legajo, String nombre, double sueldoBasico, int antiguedadAnios)`: suma 2% por cada año de antigüedad sobre el básico.
- `EmpleadoPorHora(String legajo, String nombre, double valorHora, int horasTrabajadas)`: `valorHora * horasTrabajadas`.
- `EmpleadoComisionista(String legajo, String nombre, double sueldoBase, double ventasTotales, double porcentajeComision)`: `sueldoBase + ventasTotales * (porcentajeComision / 100.0)`.
- `LiquidadorSueldos`: `double totalNomina(List<Empleado> empleados)`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  abstract class Empleado {
    + <<create>> Empleado(String, String)
    + legajo() : String
    + nombre() : String
    + {abstract} calcularSueldo() : double
  }
  class EmpleadoComisionista {
    + <<create>> EmpleadoComisionista(String, String, double, double, double)
    + calcularSueldo() : double
  }
  class EmpleadoEfectivo {
    + <<create>> EmpleadoEfectivo(String, String, double, int)
    + calcularSueldo() : double
  }
  class EmpleadoPorHora {
    + <<create>> EmpleadoPorHora(String, String, double, int)
    + calcularSueldo() : double
  }
  class LiquidadorSueldos {
    + totalNomina(List<Empleado>) : double
  }
}
Empleado <|-- EmpleadoComisionista
Empleado <|-- EmpleadoEfectivo
Empleado <|-- EmpleadoPorHora
LiquidadorSueldos ..> Empleado
```
