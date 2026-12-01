# Acceso aleatorio binario con registros de tamaño fijo

Implementá en `ar.unrn` un almacén binario usando `RandomAccessFile` donde cada registro ocupa un tamaño fijo en bytes: `int id` (4 bytes) + `double saldo` (8 bytes) + `boolean activo` (1 byte) = **13 bytes por registro**.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class AlmacenCuentasBinario {
    + <<create>> AlmacenCuentasBinario(Path)
    + escribirEnPosicion(int, CuentaBinaria) : void
    + leerEnPosicion(int) : Optional<CuentaBinaria>
    + cantidadRegistros() : long
  }
  class CuentaBinaria <<record>>
}
AlmacenCuentasBinario ..> CuentaBinaria
```

## Especificación

1. `CuentaBinaria` (record): `(int id, double saldo, boolean activo)`.
2. `AlmacenCuentasBinario`:
   - Constructor `AlmacenCuentasBinario(Path archivo)`.
   - `void escribirEnPosicion(int indice, CuentaBinaria cuenta)`: posiciona en `indice * 13L` y escribe `id`, `saldo`, `activo`. (Valida `indice >= 0`).
   - `Optional<CuentaBinaria> leerEnPosicion(int indice)`: si `indice < 0` lanza `IllegalArgumentException`; si el archivo no existe o `(indice + 1) * 13L > longitudArchivo` devuelve `Optional.empty()`.
   - `long cantidadRegistros()`: devuelve `longitudArchivo / 13` (0 si no existe).
