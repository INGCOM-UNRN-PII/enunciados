# Ejecutor de pasos transaccionales con rollback

Implementá en el paquete `ar.unrn`:

1. `PasoTransaccional` (interfaz ya provista):
   - `void ejecutar() throws TransaccionException;`
   - `void deshacer() throws TransaccionException;`
2. `TransaccionException` (checked, hereda de `Exception`) con constructores `(String mensaje)` y `(String mensaje, Throwable causa)`.
3. `CoordinadorTransaccion`:
   - `public void ejecutarTodo(List<PasoTransaccional> pasos) throws TransaccionException`
   - Validá que `pasos` no sea `null` ni contenga elementos `null` (`IllegalArgumentException`).
   - Ejecutá los pasos en orden (`0 .. n-1`).
   - Si un paso `i` falla lanzando `TransaccionException` (`errorPrincipal`), ejecutá `deshacer()` únicamente sobre los pasos ya ejecutados (`i - 1` hacia `0`, en orden inverso).
   - Si algún `deshacer()` también lanza `TransaccionException`, NO interrumpas los rollbacks restantes: adjuntala con `errorPrincipal.addSuppressed(errRollback)` y continuá.
   - Finalmente, relanzá `errorPrincipal`.

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface PasoTransaccional {
    + ejecutar() : void
    + deshacer() : void
  }
  class CoordinadorTransaccion {
    + ejecutarTodo(List<PasoTransaccional>) : void
  }
  class TransaccionException <<exception>>
}
class Exception #f4f4f4
Exception <|-- TransaccionException
CoordinadorTransaccion ..> PasoTransaccional
```
