# Historial de navegación con atrás y adelante

Implementá en el paquete `ar.unrn` la clase `HistorialNavegador` utilizando dos pilas para modelar la navegación web (`atras` y `adelante`).

## Requisitos

- `public HistorialNavegador(String urlInicial)`: inicia en `urlInicial`. Lanza `IllegalArgumentException` si es nula o en blanco.
- `public void visitar(String url)`: navega a `url`, guardando la página actual en la pila de atrás y limpiando la pila de adelante. Lanza `IllegalArgumentException` si `url` es nula o en blanco.
- `public String atras()`: retrocede una página y la devuelve. Si no hay páginas atrás, lanza `IllegalStateException`.
- `public String adelante()`: avanza una página y la devuelve. Si no hay páginas adelante, lanza `IllegalStateException`.
- `public String urlActual()`
- `public boolean puedeIrAtras()`
- `public boolean puedeIrAdelante()`
