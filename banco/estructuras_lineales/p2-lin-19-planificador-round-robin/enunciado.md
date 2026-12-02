# Planificador de procesos Round-Robin

Implementá un planificador de CPU Round-Robin en el paquete `ar.unrn` con las clases `Proceso` y `PlanificadorRoundRobin`.

## 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Round-Robin con quantum 2 para A (5), B (3) y C (1): cada proceso corre hasta 2 unidades y, si le falta, vuelve al final de la cola. La traza de `ejecutarTodo()` es A, B, C, A, B, A.
type: cpu_scheduling
title: "Round-Robin, quantum 2"
algorithm: rr
quantum: 2
processes:
  - {name: A, arrival: 0, burst: 5}
  - {name: B, arrival: 0, burst: 3}
  - {name: C, arrival: 0, burst: 1}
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
  class PlanificadorRoundRobin {
    + <<create>> PlanificadorRoundRobin(int)
    + agregarProceso(Proceso) : void
    + ejecutarTodo() : List<String>
    + pendientes() : int
  }
  class Proceso {
    + <<create>> Proceso(String, int)
    + id() : String
    + tiempoRestante() : int
  }
}
PlanificadorRoundRobin ..> Proceso
```

## Requisitos

### Clase `Proceso`
- Constructor `public Proceso(String id, int tiempoRestante)`: `id` no nulo/no vacío y `tiempoRestante > 0`; si no, lanza `IllegalArgumentException`.
- Métodos `public String id()` y `public int tiempoRestante()`.

### Clase `PlanificadorRoundRobin`
- Constructor `public PlanificadorRoundRobin(int quantum)`: si `quantum <= 0`, lanza `IllegalArgumentException`.
- `public void agregarProceso(Proceso proceso)`: si es `null`, lanza `IllegalArgumentException`. Lo encola al final.
- `public List<String> ejecutarTodo()`: simula la planificación en turnos de hasta `quantum` unidades de tiempo:
  - Desencola el proceso del frente, ejecuta `min(quantum, tiempoRestante)` unidades y registra el `id` del proceso en la lista de traza de ejecución.
  - Si le queda tiempo restante > 0, lo reencola al final.
  - Devuelve la lista con el orden de los `id` ejecutados en cada turno hasta vaciar la cola.
- `public int pendientes()`: devuelve la cantidad de procesos en cola.
