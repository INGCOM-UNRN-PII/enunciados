# Ejecutor con reintentos y causa final

Implementá en el paquete `ar.unrn`:

1. `OperacionFallible<T>` (interfaz funcional): `T ejecutar() throws Exception;`.
2. `ReintentosAgotadosException` (checked) con `intentosRealizados()` y causa (`getCause()`).
3. `EjecutorConReintentos`:
   - `public static <T> T ejecutar(OperacionFallible<T> operacion, int maxIntentos) throws ReintentosAgotadosException`
   - Si `operacion == null` o `maxIntentos <= 0`, lanzá `IllegalArgumentException`.
   - Ejecuta hasta `maxIntentos` veces. Si tiene éxito en algún intento, retorna el resultado. Si todos fallan, lanza `ReintentosAgotadosException` con `maxIntentos` y la **última excepción capturada como causa**.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface OperacionFallible<T> {
    + ejecutar() : T
  }
  class EjecutorConReintentos {
    + {static} <T> ejecutar(OperacionFallible<T>, int) : T
  }
  class ReintentosAgotadosException <<exception>>
}
class Exception #f4f4f4
Exception <|-- ReintentosAgotadosException
EjecutorConReintentos ..> OperacionFallible
```
