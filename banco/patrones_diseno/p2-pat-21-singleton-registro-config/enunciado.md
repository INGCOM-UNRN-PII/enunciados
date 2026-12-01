# Singleton — Registro de configuración thread-safe y testeable

Implementá un **Singleton** thread-safe en `ar.unrn` usando inicialización lazy con holder estático (`Initialization-on-demand holder`), ofreciendo además métodos para leer, escribir y limpiar propiedades en pruebas.

## Especificación

1. `RegistroConfiguracion`:
   - Constructor privado.
   - `static RegistroConfiguracion instancia()`: devuelve siempre la misma instancia única.
   - `void definir(String clave, String valor)`: valida clave y valor no nulos ni clave en blanco.
   - `Optional<String> obtener(String clave)`.
   - `void limpiar()`: vacía el mapa de configuración.
