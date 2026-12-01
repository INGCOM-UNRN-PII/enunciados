# Memento — Editor de documento con snapshots de estado

Implementá el patrón **Memento** en `ar.unrn` para guardar y restaurar versiones del contenido de un editor de documentos sin exponer su representación interna fuera del originador.

## Especificación

1. `MementoDocumento` (clase o record inmutable): encapsula el estado (`String contenido`, `int cursor`).
2. `EditorDocumento` (Originator):
   - Inicia con `contenido = ""`, `cursor = 0`.
   - `void escribir(String texto)`: concatena `texto` y mueve `cursor` al final.
   - `void moverCursor(int posicion)`: valida `0 <= posicion <= contenido.length()`.
   - `MementoDocumento guardar()`.
   - `void restaurar(MementoDocumento memento)`.
   - `String contenido()`, `int cursor()`.
3. `HistorialVersiones` (Caretaker):
   - `void guardarSnapshot(MementoDocumento memento)`
   - `Optional<MementoDocumento> deshacerUltimo()`: extrae y devuelve el último snapshot (LIFO) o `Optional.empty()` si está vacío.
   - `int cantidadSnapshots()`.
