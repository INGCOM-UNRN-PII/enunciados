# Serialización y deserialización de mapa plano en JSON

Implementá en el paquete `ar.unrn` la clase `JsonPlanoCodec` sin usar librerías externas, capaz de serializar y deserializar objetos JSON planos `Map<String, String>` (por ejemplo `{"host":"localhost","ruta":"C:\\app"}`).

## Requisitos

- `public String serializar(Map<String, String> mapa)`: escapa `\`, `"` y `
`.
- `public Map<String, String> deserializar(String json)`: parsea un objeto JSON `{ "k": "v", ... }` soportando espacios en blanco y escapes `"`, `\`, `
`. Lanza `IllegalArgumentException` si la sintaxis es inválida.
- `public void guardar(Path archivo, Map<String, String> mapa)`
- `public Map<String, String> cargar(Path archivo)`: si no existe, devuelve mapa vacío.
