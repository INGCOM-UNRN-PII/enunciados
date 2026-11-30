# Cola con prioridad ordenada para turnos

Implementá en el paquete `ar.unrn` un sistema de turnos médicos con prioridad:

- `public record Turno(String paciente, int prioridad)` (o clase equivalente con `paciente()` y `prioridad()`): donde un número menor representa mayor urgencia (ej. prioridad `1` es más urgente que `3`). Si `paciente` es nulo o vacío (`isBlank()`), o `prioridad <= 0`, debe lanzar `IllegalArgumentException`.
- `public class ColaPrioridadTurnos`:
  - `public void encolar(Turno turno)`: inserta manteniendo la cola ordenada por prioridad ascendente. Ante igual prioridad, debe respetar orden de llegada (FIFO). Lanza `IllegalArgumentException` si `turno == null`.
  - `public Turno atenderSiguiente()`: remueve y devuelve el turno más urgente. Lanza `IllegalStateException` si no hay turnos.
  - `public Turno verSiguiente()`: devuelve el siguiente sin removerlo. Lanza `IllegalStateException` si no hay turnos.
  - `public int tamanio()`
  - `public boolean estaVacia()`
