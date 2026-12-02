# Buffer circular de métricas con ventana móvil

Implementá en el paquete `ar.unrn` la clase `BufferMetricas` que almacene como máximo las últimas `N` muestras numéricas (`double`), sobrescribiendo la más antigua cuando el buffer está lleno.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Con capacidad 4 y las muestras 10, 20, 30, 40 y 50: la quinta pisa la más antigua (10). En orden cronológico quedan 20, 30, 40 y 50.
type: queue
variant: ring
title: "Buffer de 4 después de registrar 10, 20, 30, 40 y 50"
capacity: 4
frontIndex: 1
values: [20, 30, 40, 50]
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
  class BufferMetricas {
    + <<create>> BufferMetricas(int)
    + registrar(double) : void
    + promedio() : double
    + maximo() : double
    + minimo() : double
    + cantidadActual() : int
    + ultimasMuestras() : List<Double>
  }
}
```

## Requisitos

- `public BufferMetricas(int capacidad)`: si `capacidad <= 0`, lanza `IllegalArgumentException`.
- `public void registrar(double valor)`: registra `valor`. Si `Double.isNaN(valor)` o `Double.isInfinite(valor)`, lanza `IllegalArgumentException`.
- `public double promedio()`: devuelve el promedio de las muestras actuales. Lanza `IllegalStateException` si no hay muestras.
- `public double maximo()`: devuelve el máximo actual. Lanza `IllegalStateException` si no hay muestras.
- `public double minimo()`: devuelve el mínimo actual. Lanza `IllegalStateException` si no hay muestras.
- `public int cantidadActual()`
- `public java.util.List<Double> ultimasMuestras()`: devuelve las muestras en orden cronológico (de la más antigua a la más reciente).
