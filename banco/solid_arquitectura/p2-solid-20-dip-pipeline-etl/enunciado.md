# DIP — Pipeline ETL desacoplado de origen y destino

Diseñá en `ar.unrn` un pipeline ETL (Extract, Transform, Load) que dependa exclusivamente de abstracciones para extraer, transformar y cargar registros.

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
