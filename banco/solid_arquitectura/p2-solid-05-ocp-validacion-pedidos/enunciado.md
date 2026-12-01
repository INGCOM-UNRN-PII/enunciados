# OCP — Pipeline de reglas de validación de pedidos

Construí un validador de pedidos extensible en `ar.unrn` donde cada regla de negocio se implementa por separado.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface ReglaPedido {
    + validar(Pedido) : Optional<String>
  }
  class Pedido <<record>>
  class ReglaCantidadMinima {
    + <<create>> ReglaCantidadMinima(int)
    + validar(Pedido) : Optional<String>
  }
  class ReglaClienteActivo {
    + validar(Pedido) : Optional<String>
  }
  class ReglaMontoMaximo {
    + <<create>> ReglaMontoMaximo(double)
    + validar(Pedido) : Optional<String>
  }
  class ResultadoValidacion {
    + <<create>> ResultadoValidacion(List<String>)
    + esValido() : boolean
    + errores() : List<String>
  }
  class ValidadorPedido {
    + <<create>> ValidadorPedido(List<ReglaPedido>)
    + validar(Pedido) : ResultadoValidacion
  }
}
ReglaPedido <|.. ReglaCantidadMinima
ReglaPedido <|.. ReglaClienteActivo
ReglaPedido <|.. ReglaMontoMaximo
ReglaCantidadMinima ..> Pedido
ReglaClienteActivo ..> Pedido
ReglaMontoMaximo ..> Pedido
ReglaPedido ..> Pedido
ValidadorPedido ..> Pedido
ValidadorPedido ..> ReglaPedido
ValidadorPedido ..> ResultadoValidacion
```

## Especificación

1. `Pedido` (record): `(String id, double monto, int cantidadItems, boolean clienteActivo)`.
2. `ResultadoValidacion` (clase):
   - `boolean esValido()` (true si la lista de errores está vacía).
   - `List<String> errores()` (inmutable).
3. `ReglaPedido` (interfaz):
   - `Optional<String> validar(Pedido pedido)` (devuelve `Optional.empty()` si cumple la regla, o un mensaje de error si falla).
4. Reglas concretas:
   - `ReglaClienteActivo`: falla con `"El cliente no está activo"` si `!pedido.clienteActivo()`.
   - `ReglaCantidadMinima(int minimo)`: falla con `"Cantidad insuficiente"` si `pedido.cantidadItems() < minimo`.
   - `ReglaMontoMaximo(double maximo)`: falla con `"Monto excede el límite"` si `pedido.monto() > maximo`.
5. `ValidadorPedido` (clase):
   - Constructor `ValidadorPedido(List<ReglaPedido> reglas)`.
   - `ResultadoValidacion validar(Pedido pedido)`: evalúa **todas** las reglas y acumula todos los errores encontrados.
