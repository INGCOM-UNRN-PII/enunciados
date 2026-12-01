# Max-Heap indexado con actualización de prioridad

Implementá en el paquete `ar.unrn` la clase `MaxHeapActualizable<K>` que mantenga pares `(clave, prioridad)` en un **Max-Heap** respaldado por un arreglo/lista y un `HashMap<K, Integer>` de posiciones para poder actualizar la prioridad de cualquier clave en **O(log n)**.

## 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class MaxHeapActualizable<K> {
    + insertar(K, int) : void
    + actualizarPrioridad(K, int) : void
    + extraerMaximo() : K
    + verMaximo() : K
    + contiene(K) : boolean
    + tamanio() : int
  }
}
```

## Requisitos

- `public void insertar(K clave, int prioridad)`: si `clave == null` o ya existe, lanza `IllegalArgumentException`.
- `public void actualizarPrioridad(K clave, int nuevaPrioridad)`: actualiza la prioridad de `clave` y reacomoda el heap hacia arriba o hacia abajo según corresponda. Si `clave == null` o no existe, lanza `NoSuchElementException`.
- `public K extraerMaximo()`: extrae y devuelve la clave con mayor prioridad. Si está vacío, lanza `NoSuchElementException`.
- `public K verMaximo()`: devuelve sin extraer la clave con mayor prioridad. Si está vacío, lanza `NoSuchElementException`.
- `public boolean contiene(K clave)` y `public int tamanio()`.
