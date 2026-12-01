# Parser robusto de eventos con errores detallados por línea

Implementá en el paquete `ar.unrn`:

1. `EventoSistema` (inmutable): `LocalDate fecha()`, `String nivel()`, `String mensaje()`.
2. `ParseoDetalladoException` (checked, hereda de `Exception`):
   - Constructor `(int numeroLinea, String campo, String mensaje, Throwable causa)`.
   - Getters `numeroLinea()`, `campo()`.
3. `ResultadoParseoEventos`:
   - Getters `List<EventoSistema> eventos()` y `List<ParseoDetalladoException> errores()`.
4. `ParserEventos`:
   - `public EventoSistema parsearLinea(String linea, int numeroLinea) throws ParseoDetalladoException`:
     - Formato esperado: `YYYY-MM-DD;NIVEL;MENSAJE` (exactamente 3 partes al hacer `split(";", -1)`).
     - Niveles válidos: `"INFO"`, `"WARN"`, `"ERROR"`.
     - Validá:
       1. `linea == null || linea.isBlank()` -> `ParseoDetalladoException(numeroLinea, "linea", "Línea vacía o nula", null)`.
       2. Cantidad de campos `!= 3` -> `ParseoDetalladoException(numeroLinea, "formato", "Cantidad de campos inválida", null)`.
       3. `fecha` inválida (`LocalDate.parse`) -> `ParseoDetalladoException(numeroLinea, "fecha", "Fecha inválida", ex)`.
       4. `nivel` inválido -> `ParseoDetalladoException(numeroLinea, "nivel", "Nivel inválido", null)`.
       5. `mensaje.isBlank()` -> `ParseoDetalladoException(numeroLinea, "mensaje", "Mensaje vacío", null)`.
   - `public ResultadoParseoEventos parsearLote(List<String> lineas)`:
     - Recorre todas las líneas (`1`-based) y recolecta eventos válidos y excepciones detalladas sin abortar. Si `lineas == null`, lanza `IllegalArgumentException`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class EventoSistema {
    + <<create>> EventoSistema(LocalDate, String, String)
    + fecha() : LocalDate
    + nivel() : String
    + mensaje() : String
  }
  class ParserEventos {
    + parsearLinea(String, int) : EventoSistema
    + parsearLote(List<String>) : ResultadoParseoEventos
  }
  class ResultadoParseoEventos {
    + <<create>> ResultadoParseoEventos(List<EventoSistema>, List<ParseoDetalladoException>)
    + eventos() : List<EventoSistema>
    + errores() : List<ParseoDetalladoException>
  }
  class ParseoDetalladoException <<exception>>
}
class Exception #f4f4f4
Exception <|-- ParseoDetalladoException
ParserEventos ..> EventoSistema
ParserEventos ..> ResultadoParseoEventos
ResultadoParseoEventos ..> EventoSistema
```
