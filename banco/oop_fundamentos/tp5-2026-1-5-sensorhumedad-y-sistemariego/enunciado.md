## [1.5] SensorHumedad y SistemaRiego

El sistema de riego no consulta el sensor. El sensor "evalúa" el entorno y ordena al riego actuar.

- **Clase `SensorHumedad`**:
    - `public void evaluarEntorno(SistemaRiego riego)` (Si la humedad < umbral, llama a `riego.activar()`).
- **Clase `SistemaRiego`**:
    - `public void activar()`
    - `public void desactivar()`
