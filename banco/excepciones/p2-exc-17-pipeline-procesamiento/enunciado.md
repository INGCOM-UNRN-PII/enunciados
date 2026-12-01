# Pipeline de etapas con errores contextualizados

Implementá en el paquete `ar.unrn`:

1. `EtapaTexto` (interfaz ya provista):
   - `String nombre();`
   - `String aplicar(String entrada) throws Exception;`
2. `PipelineException` (checked, hereda de `Exception`):
   - Constructor `public PipelineException(String etapa, int indiceEtapa, Throwable causa)` con mensaje `"Fallo en etapa '" + etapa + "' (indice " + indiceEtapa + ")"` y guardando `causa`.
   - Getters `public String etapa()` y `public int indiceEtapa()`.
3. `PipelineTexto`:
   - Constructor `public PipelineTexto(List<EtapaTexto> etapas)` (rechaza `null` o elementos `null` con `IllegalArgumentException`).
   - `public String ejecutarEstricto(String entrada) throws PipelineException`: si `entrada == null`, lanza `IllegalArgumentException`. Aplica cada etapa secuencialmente; si alguna falla, la envuelve en `PipelineException(etapa.nombre(), indice, ex)` y la lanza.
   - `public ResultadoPipeline ejecutarTolerante(String entrada)`: si una etapa falla, registra el mensaje de error en una lista, conserva el valor anterior sin modificar y continúa con la siguiente etapa. Devuelve `ResultadoPipeline(valorFinal, errores)`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EtapaTexto {
    + nombre() : String
    + aplicar(String) : String
  }
  class PipelineTexto {
    + <<create>> PipelineTexto(List<EtapaTexto>)
    + ejecutarEstricto(String) : String
    + ejecutarTolerante(String) : ResultadoPipeline
  }
  class ResultadoPipeline {
    + <<create>> ResultadoPipeline(String, List<String>)
    + valorFinal() : String
    + errores() : List<String>
  }
  class PipelineException <<exception>>
}
class Exception #f4f4f4
Exception <|-- PipelineException
PipelineTexto ..> EtapaTexto
PipelineTexto ..> ResultadoPipeline
```
