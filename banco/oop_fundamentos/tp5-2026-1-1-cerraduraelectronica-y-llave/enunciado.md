## [1.1] CerraduraElectrónica y Llave

La cerradura no expone su código secreto. La llave intenta abrirla pasando "su esencia".

- **Clase `Llave`**:
    - `public boolean tieneMismoCodigo(String codigo)`
- **Clase `Cerradura`**:
    - `public void intentarApertura(Llave llave)`
    - `public boolean estaBloqueada()`
