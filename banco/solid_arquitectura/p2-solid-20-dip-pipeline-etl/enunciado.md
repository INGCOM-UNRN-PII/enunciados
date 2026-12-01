# DIP — Pipeline ETL desacoplado de origen y destino

Diseñá en `ar.unrn` un pipeline ETL (Extract, Transform, Load) que dependa exclusivamente de abstracciones para extraer, transformar y cargar registros.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface CargadorDatos<R> {
    + cargar(List<R>) : void
  }
  interface ExtractorDatos<T> {
    + extraer() : List<T>
  }
  interface TransformadorDatos<T,  R> {
    + transformar(T) : R
  }
  class PipelineEtl<T,  R> {
    + <<create>> PipelineEtl(ExtractorDatos<T>, TransformadorDatos<T, R>, CargadorDatos<R>)
    + ejecutar() : ResultadoEtl
  }
  class ResultadoEtl <<record>>
}
PipelineEtl ..> CargadorDatos
PipelineEtl ..> ExtractorDatos
PipelineEtl ..> ResultadoEtl
PipelineEtl ..> TransformadorDatos
```

## Especificación

1. `ExtractorDatos<T>` (interfaz): `List<T> extraer()`.
2. `TransformadorDatos<T, R>` (interfaz): `R transformar(T entrada)`.
3. `CargadorDatos<R>` (interfaz): `void cargar(List<R> registros)`.
4. `ResultadoEtl` (record): `(int extraidos, int cargados, int descartados)`.
5. `PipelineEtl<T, R>`:
   - Constructor `PipelineEtl(ExtractorDatos<T> extractor, TransformadorDatos<T, R> transformador, CargadorDatos<R> cargador)`.
   - `ResultadoEtl ejecutar()`:
     - Extrae los elementos. Si `transformador.transformar(item)` devuelve `null`, se contabiliza como descartado y no se carga.
     - Invoca `cargador.cargar(listaTransformados)` con los no nulos y devuelve `ResultadoEtl`.
