## [1.2] TanqueAgua y Bomba

La bomba llena el tanque, pero es el tanque quien decide si acepta el agua.

- **Clase `Tanque`**:
    - `public void recibirAgua(double litros)` (Si supera el máximo, solo acepta lo necesario).
    - `public boolean estaLleno()`
- **Clase `Bomba`**:
    - `public void bombear(Tanque tanque, double cantidad)` (Solo bombea si el tanque no avisa que está lleno).
