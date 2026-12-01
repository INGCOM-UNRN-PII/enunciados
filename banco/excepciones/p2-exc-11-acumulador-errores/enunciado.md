# Acumulador de múltiples errores de validación

Implementá en el paquete `ar.unrn`:

1. `ValidacionMultipleException` (checked) que almacena `List<String> errores` (copia inmutable).
2. `ValidadorPedido` con:
   - `public static void validar(String cliente, int cantidadItems, double total) throws ValidacionMultipleException`
   - Reglas que deben evaluarse **todas** antes de lanzar la excepción:
     - Si `cliente == null || cliente.isBlank()`, agregá `"Cliente obligatorio"`.
     - Si `cantidadItems <= 0`, agregá `"Cantidad debe ser positiva"`.
     - Si `total < 0`, agregá `"Total no puede ser negativo"`.
   - Si la lista de errores no está vacía, lanzá `ValidacionMultipleException`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ValidadorPedido {
    + {static} validar(String, int, double) : void
  }
  class ValidacionMultipleException <<exception>>
}
class Exception #f4f4f4
Exception <|-- ValidacionMultipleException
```
