# Tabla Hash con direccionamiento abierto (linear probing)

Implementá en el paquete `ar.unrn` la clase `TablaHashLineal<K, V>` usando direccionamiento abierto con sondeo lineal (*linear probing*) y marcadores de borrado (*tombstones*).

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Sondeo lineal en 8 posiciones (cubeta `clave % 8`): si la posición está ocupada se prueba la siguiente. 28 empieza en 4 y termina en 7. Con 4 de 8 ocupadas, la carga es 0,5 (el umbral de la consigna es 0,6).
type: hash_table
title: "Sondeo lineal: 8 posiciones"
size: 8
keys: [12, 20, 5, 28]
collision: linear
```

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
