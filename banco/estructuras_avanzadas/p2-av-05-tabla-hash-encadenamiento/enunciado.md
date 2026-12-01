# Tabla Hash con encadenamiento separado y rehashing

Implementá en el paquete `ar.unrn` la clase `TablaHashEncadenada<K, V>` usando un arreglo de listas enlazadas propias (buckets) para resolver colisiones por encadenamiento separado.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class TablaHashEncadenada<K,  V> {
    + <<create>> TablaHashEncadenada()
    + poner(K, V) : void
    + obtener(K) : Optional<V>
    + eliminar(K) : boolean
    + contiene(K) : boolean
    + tamanio() : int
    + capacidadActual() : int
  }
}
```

## Requisitos

- `public TablaHashEncadenada()`: capacidad inicial `8` cubetas.
- `public void poner(K clave, V valor)`: si `clave == null` o `valor == null`, lanza `IllegalArgumentException`. Si la clave existe, reemplaza el valor. Si luego de insertar el factor de carga (`tamanio / capacidad`) supera `0.75`, duplica la cantidad de cubetas y reubica todas las entradas.
- `public java.util.Optional<V> obtener(K clave)`
- `public boolean eliminar(K clave)`: devuelve `true` si existía y la removió.
- `public boolean contiene(K clave)`
- `public int tamanio()`
- `public int capacidadActual()`
