## [1.3] Usuario y ProcesadorSeguridad

El usuario no entrega su `String` de contraseña; el procesador le solicita que se valide.

- **Clase `Usuario`**:
    - `public boolean validarCredenciales(String intento)`
- **Clase `ProcesadorSeguridad`**:
    - `public void realizarLogin(Usuario usuario, String password)`
