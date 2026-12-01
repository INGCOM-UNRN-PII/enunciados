# Servicio de tokens expirables con Reloj y GeneradorCodigo

Implementá en el paquete `ar.unrn`:

1. `RelojInstant` (interfaz ya provista): `Instant ahora();`.
2. `GeneradorCodigo` (interfaz ya provista): `String generar();`.
3. `ServicioTokens`:
   - Constructor `public ServicioTokens(RelojInstant reloj, GeneradorCodigo generador, Duration ttl)`: valida no nulos y `ttl` positivo (`!ttl.isZero() && !ttl.isNegative()`), sino `IllegalArgumentException`.
   - `public String emitir(String usuario)`: `usuario` no vacío (`IllegalArgumentException`), genera código con `generador.generar()`, lo registra asociado al usuario con expiración `reloj.ahora().plus(ttl)` y devuelve el código.
   - `public boolean esValido(String codigo)`: devuelve `true` si existe, no fue revocado y `reloj.ahora().isBefore(expiracion)` (en el instante exacto `expiracion`, ya venció -> `false`).
   - `public void revocar(String codigo)`: marca el código como revocado (si no existe, no hace nada).

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  interface GeneradorCodigo {
    + generar() : String
  }
  interface RelojInstant {
    + ahora() : Instant
  }
  class ServicioTokens {
    + <<create>> ServicioTokens(RelojInstant, GeneradorCodigo, Duration)
    + emitir(String) : String
    + esValido(String) : boolean
    + revocar(String) : void
  }
}
ServicioTokens ..> GeneradorCodigo
ServicioTokens ..> RelojInstant
```
