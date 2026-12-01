# Tabla Hash con direccionamiento abierto (linear probing)

Implementá en el paquete `ar.unrn` la clase `TablaHashLineal<K, V>` usando direccionamiento abierto con sondeo lineal (*linear probing*) y marcadores de borrado (*tombstones*).

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class TablaHashLineal<K,  V> {
    + <<create>> TablaHashLineal()
    + poner(K, V) : void
    + obtener(K) : Optional<V>
    + eliminar(K) : boolean
    + tamanio() : int
    + factorDeCarga() : double
  }
}
```

## Requisitos

- `public TablaHashLineal()`: capacidad inicial `8`.
- `public void poner(K clave, V valor)`: si `clave == null` o `valor == null`, lanza `IllegalArgumentException`. Si el factor de carga `(tamanio + tombstones) / capacidad` supera `0.6`, duplica la capacidad y rehashea limpiando los tombstones.
- `public java.util.Optional<V> obtener(K clave)`
- `public boolean eliminar(K clave)`: marca la celda como borrada sin romper la cadena de sondeo.
- `public int tamanio()`
- `public double factorDeCarga()`: devuelve `(double) tamanio() / capacidadActual`.
