# Historial de transacciones con verificación CRC32 por línea

Implementá en `ar.unrn` un historial de transacciones persistido en archivo donde cada línea incluye un checksum `CRC32` para detectar corrupción o manipulación externa.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class HistorialTransaccionesChecksum {
    + <<create>> HistorialTransaccionesChecksum(Path)
    + registrar(TransaccionRegistrada) : void
    + leerTodas() : List<TransaccionRegistrada>
  }
  class TransaccionRegistrada <<record>>
  class CorrupcionDatosException <<exception>>
}
class RuntimeException #f4f4f4
RuntimeException <|-- CorrupcionDatosException
HistorialTransaccionesChecksum ..> TransaccionRegistrada
```

## Especificación

1. `TransaccionRegistrada` (record): `(String id, String cuenta, double monto)`.
2. `CorrupcionDatosException` (extiende `RuntimeException`).
3. `HistorialTransaccionesChecksum`:
   - Constructor `HistorialTransaccionesChecksum(Path archivo)`.
   - `void registrar(TransaccionRegistrada tx)`: escribe `id|cuenta|monto|crc32` donde `crc32` es el valor de `java.util.zip.CRC32` calculado sobre `"id|cuenta|monto"` (UTF-8).
   - `List<TransaccionRegistrada> leerTodas()`: lee todas las líneas y verifica el CRC32 de cada una; si alguna línea está malformada o su CRC32 no coincide lanza `CorrupcionDatosException`.
