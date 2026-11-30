## [1.6] Ticket y Molinete

El molinete no lee los datos del ticket; le pide al ticket que se valide para un acceso único.

- **Clase `Ticket`**:
    - `public boolean validarIngreso()` (Retorna true solo la primera vez).
- **Clase `Molinete`**:
    - `public void dejarPasar(Ticket t)` (Solo se abre si la validación del ticket es exitosa).

---

## [2] Sistemas de Objetos (Lógica de Colaboración)

En estos ejercicios, las pistas disminuyen. Debes identificar qué objeto es responsable de cada acción sin usar getters
para lógica de decisión.
