## [1.4] Cronómetro y Botón

El botón no sabe qué hora es; solo le avisa al cronómetro que hubo una acción del usuario.

- **Clase `Cronometro`**:
    - `public void registrarPulso()` (Cambia internamente entre estados: Iniciar -> Pausar -> Reiniciar).
- **Clase `Boton`**:
    - `public void presionar(Cronometro crono)`
