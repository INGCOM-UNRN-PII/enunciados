# Almacén de métricas en archivo con consultas por rango de fechas

Implementá en `ar.unrn` un repositorio de métricas diarias persistido en archivo que permita consultar registros por rango de fechas (`LocalDate` inclusive).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class MetricaDiaria <<record>>
  class RepositorioMetricasArchivo {
    + <<create>> RepositorioMetricasArchivo(Path)
    + guardar(MetricaDiaria) : void
    + buscarEntre(LocalDate, LocalDate) : List<MetricaDiaria>
  }
}
RepositorioMetricasArchivo ..> MetricaDiaria
```

## Especificación

1. `MetricaDiaria` (record): `(LocalDate fecha, String nombre, double valor)`.
2. `RepositorioMetricasArchivo`:
   - Constructor `RepositorioMetricasArchivo(Path archivo)`.
   - `void guardar(MetricaDiaria metrica)`: persiste `fecha;nombre;valor`.
   - `List<MetricaDiaria> buscarEntre(LocalDate desdeInclusive, LocalDate hastaInclusive)`: lee desde archivo y devuelve las métricas cuya fecha esté en `[desdeInclusive, hastaInclusive]`, ordenadas por fecha ascendente.
   - Si `desdeInclusive.isAfter(hastaInclusive)` lanza `IllegalArgumentException`.
