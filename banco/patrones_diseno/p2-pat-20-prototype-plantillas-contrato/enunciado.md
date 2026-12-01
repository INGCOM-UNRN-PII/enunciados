# Prototype — Clonación profunda de plantillas de contrato

Implementá el patrón **Prototype** en `ar.unrn` para clonar plantillas de contrato con copia profunda de sus cláusulas, evitando efectos colaterales sobre la plantilla original.

## Especificación

1. `Clonable<T>` (interfaz): `T clonar()`.
2. `PlantillaContrato` (implementa `Clonable<PlantillaContrato>`):
   - Constructor `PlantillaContrato(String titulo, List<String> clausulas)`.
   - `String titulo()`, `void cambiarTitulo(String nuevoTitulo)`.
   - `List<String> clausulas()`, `void agregarClausula(String clausula)`.
   - `PlantillaContrato clonar()`: devuelve una nueva instancia con copia independiente de la lista de cláusulas.
3. `RegistroPlantillas`:
   - `void registrar(String clave, PlantillaContrato plantilla)`
   - `PlantillaContrato crearDesde(String clave)`: devuelve un clon de la plantilla registrada (lanza `IllegalArgumentException` si la clave no existe).
