# Migración de esquema CSV v1 a v2 con validación

Implementá en `ar.unrn` un migrador de archivos CSV desde el formato v1 (`id,nombre,precio`) al formato v2 (`id,nombre,precio,moneda,activo`).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class MigradorCsvProductos {
    + migrar(Path, Path, String) : ResultadoMigracion
  }
  class ResultadoMigracion <<record>>
}
MigradorCsvProductos ..> ResultadoMigracion
```

## Especificación

1. `ResultadoMigracion` (record): `(int filasMigradas, int filasOmitidas)`.
2. `MigradorCsvProductos`:
   - `ResultadoMigracion migrar(Path origenV1, Path destinoV2, String monedaPorDefecto)`:
     - Valida que `origenV1` exista y `monedaPorDefecto` no sea nula ni en blanco.
     - Escribe en `destinoV2` el encabezado `id,nombre,precio,moneda,activo`.
     - Por cada fila de datos de v1 (saltando el encabezado `id,nombre,precio` y líneas en blanco):
       - Si tiene 3 columnas válidas (`id` no blanco, `nombre` no blanco, `precio` double `>= 0`), escribe `id,nombre,precio,monedaPorDefecto,true` e incrementa `filasMigradas`.
       - Si la fila es inválida (cantidad de columnas distinta de 3, campos vacíos o precio inválido/negativo), la omite e incrementa `filasOmitidas`.
