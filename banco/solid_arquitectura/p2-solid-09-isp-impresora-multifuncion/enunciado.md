# ISP — Segregación de capacidades en dispositivos de oficina

Aplicá el **Principio de Segregación de Interfaces (ISP)** en `ar.unrn` para evitar que una impresora simple deba implementar `escanear()` o `enviarFax()`.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface EnviableFax {
    + enviarFax(String, String) : void
  }
  interface Escaneable {
    + escanear(String) : String
  }
  interface Imprimible {
    + imprimir(String) : String
  }
  class CentroCopiado {
    + imprimirLote(Imprimible, List<String>) : List<String>
    + fotocopiar(Escaneable, Imprimible, String) : String
  }
  class EscanerRed {
    + escanear(String) : String
  }
  class ImpresoraBasica {
    + imprimir(String) : String
  }
  class Multifuncion {
    + imprimir(String) : String
    + escanear(String) : String
    + enviarFax(String, String) : void
    + faxesEnviados() : List<String>
  }
}
EnviableFax <|.. Multifuncion
Escaneable <|.. EscanerRed
Escaneable <|.. Multifuncion
Imprimible <|.. ImpresoraBasica
Imprimible <|.. Multifuncion
CentroCopiado ..> Escaneable
CentroCopiado ..> Imprimible
```

## Especificación

1. Interfaces pequeñas y cohesivas:
   - `Imprimible`: `String imprimir(String documento)`
   - `Escaneable`: `String escanear(String origen)`
   - `EnviableFax`: `void enviarFax(String numeroDestino, String contenido)`

2. `ImpresoraBasica` (implementa solo `Imprimible`):
   - `imprimir(documento)`: si `documento == null || documento.isBlank()` lanza `IllegalArgumentException`. Devuelve `"[IMPRESO] " + documento`.

3. `EscanerRed` (implementa solo `Escaneable`):
   - `escanear(origen)`: si `origen == null || origen.isBlank()` lanza `IllegalArgumentException`. Devuelve `"[ESCANEADO:" + origen + "]"`.

4. `Multifuncion` (implementa `Imprimible`, `Escaneable`, `EnviableFax`):
   - `imprimir(doc)` -> `"[MF-IMPRESO] " + doc`
   - `escanear(origen)` -> `"[MF-ESCANEADO:" + origen + "]"`
   - `enviarFax(num, contenido)` -> registra el fax enviado en una lista interna `faxesEnviados()` con formato `num + ":" + contenido` (validando ambos no nulos ni en blanco).

5. `CentroCopiado` (clase):
   - `List<String> imprimirLote(Imprimible dispositivo, List<String> documentos)`
   - `String fotocopiar(Escaneable escaner, Imprimible impresora, String origen)`: escanea el origen y lo imprime en la impresora.
