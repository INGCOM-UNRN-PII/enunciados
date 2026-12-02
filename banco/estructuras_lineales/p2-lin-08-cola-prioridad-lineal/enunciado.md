# Cola con prioridad ordenada para turnos

Implementá en el paquete `ar.unrn` un sistema de turnos médicos con prioridad:

- `public record Turno(String paciente, int prioridad)` (o clase equivalente con `paciente()` y `prioridad()`): donde un número menor representa mayor urgencia (ej. prioridad `1` es más urgente que `3`). Si `paciente` es nulo o vacío (`isBlank()`), o `prioridad <= 0`, debe lanzar `IllegalArgumentException`.
- `public class ColaPrioridadTurnos`:
  - `public void encolar(Turno turno)`: inserta manteniendo la cola ordenada por prioridad ascendente. Ante igual prioridad, debe respetar orden de llegada (FIFO). Lanza `IllegalArgumentException` si `turno == null`.
  - `public Turno atenderSiguiente()`: remueve y devuelve el turno más urgente. Lanza `IllegalStateException` si no hay turnos.
  - `public Turno verSiguiente()`: devuelve el siguiente sin removerlo. Lanza `IllegalStateException` si no hay turnos.
  - `public int tamanio()`
  - `public boolean estaVacia()`

### 🔍 Cómo funciona

Un ejemplo paso a paso de lo que pide la consigna (no es la única forma de resolverlo).

```{dibu}
:caption: Cada turno se inserta en su lugar según la prioridad (menor es más urgente); ante igual prioridad va después de los que ya estaban (FIFO).
type: trace_table
title: "Turnos encolados en orden de llegada"
operationHeader: encolar
operations: ["Ana (3)", "Beto (1)", "Caro (3)", "Dani (2)"]
columns: ["cola (siguiente → último)"]
rows:
  - ["Ana(3)"]
  - ["Beto(1), Ana(3)"]
  - ["Beto(1), Ana(3), Caro(3)"]
  - ["Beto(1), Dani(2), Ana(3), Caro(3)"]
```

### 🧩 Diagrama de clases

```plantuml
:caption: Tipos del ejercicio y su API pública: los del código inicial y los que pide la consigna. Las flechas llenas son herencia (o implementación, punteadas) y las punteadas finas, dependencias.
:name: diagrama-clases
hide empty members
set separator none
skinparam classAttributeIconSize 0
skinparam shadowing false
package ar.unrn {
  class ColaPrioridadTurnos {
    + encolar(Turno) : void
    + atenderSiguiente() : Turno
    + verSiguiente() : Turno
    + tamanio() : int
    + estaVacia() : boolean
  }
  class Turno <<record>>
}
ColaPrioridadTurnos ..> Turno
```
