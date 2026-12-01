# Planificador de materias con correlativas (DAG)

Implementá en el paquete `ar.unrn` la clase `PlanDeEstudios` para modelar materias y sus correlativas mediante un grafo dirigido acíclico (DAG):

## Requisitos

- `public void agregarMateria(String codigo)`: registra una materia (si es nula/vacía lanza `IllegalArgumentException`).
- `public void agregarCorrelativa(String materia, String correlativa)`: indica que para cursar `materia` es necesario haber aprobado `correlativa`. Ambas deben existir.
- `public List<String> materiasHabilitadas(Set<String> aprobadas)`: devuelve ordenadas alfabéticamente las materias que aún NO están en `aprobadas` pero tienen todas sus correlativas en `aprobadas`.
- `public List<String> ordenSugerido()`: devuelve un orden topológico válido para cursar todas las materias (desempatando alfabéticamente usando cola de prioridad). Si existe un ciclo de correlativas, lanza `IllegalStateException`.
