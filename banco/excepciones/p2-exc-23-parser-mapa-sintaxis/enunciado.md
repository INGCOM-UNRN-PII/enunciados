# Parser estricto de diccionario con reporte de posición de error

Implementá en el paquete `ar.unrn`:

1. `SintaxisException` (checked, hereda de `Exception`):
   - Constructor `(int posicion, String mensaje)`.
   - Getter `public int posicion()`.
2. `ParserDiccionario`:
   - `public Map<String, String> parsear(String texto) throws SintaxisException`:
     - Formato válido: `{clave1=valor1, clave2=valor2}` (permite espacios alrededor de llaves, comas y `=`, y `{}` vacío).
     - Reglas de error con `SintaxisException`:
       - `texto == null || texto.isBlank()` -> posición `0`.
       - No empieza con `{` (tras espacios iniciales) -> posición del primer carácter no blanco.
       - No termina con `}` -> posición `texto.length() - 1`.
       - Algún par sin exactamente un `=` o con clave/valor vacío -> posición del inicio del par inválido.
       - Claves duplicadas -> posición del par duplicado.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ParserDiccionario {
    + parsear(String) : Map<String, String>
  }
  class SintaxisException <<exception>>
}
class Exception #f4f4f4
Exception <|-- SintaxisException
```
