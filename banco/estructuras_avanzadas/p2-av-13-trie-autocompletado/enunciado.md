# Trie (árbol de prefijos) con autocompletado

Implementá en el paquete `ar.unrn` la clase `Trie` que almacene palabras (cadenas no nulas y no vacías) y permita búsquedas exactas, eliminación y autocompletado ordenado lexicográficamente.

## Requisitos

- `public void insertar(String palabra)`: si `palabra == null || palabra.isEmpty()`, lanza `IllegalArgumentException`.
- `public boolean contiene(String palabra)`: devuelve `true` si la palabra exacta está almacenada (`false` si es `null` o no está).
- `public boolean empiezaCon(String prefijo)`: devuelve `true` si existe al menos una palabra con ese prefijo (`false` si `prefijo == null`).
- `public List<String> autocompletar(String prefijo)`: devuelve una lista ordenada alfabéticamente con todas las palabras que comienzan con `prefijo`. Si `prefijo == null`, lanza `IllegalArgumentException`.
- `public boolean eliminar(String palabra)`: elimina la palabra si existía y devuelve `true`, o `false` si no existía.
- `public int tamanio()`: devuelve la cantidad de palabras distintas almacenadas.
