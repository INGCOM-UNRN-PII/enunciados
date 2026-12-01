# Planificador de procesos Round-Robin

Implementá un planificador de CPU Round-Robin en el paquete `ar.unrn` con las clases `Proceso` y `PlanificadorRoundRobin`.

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
