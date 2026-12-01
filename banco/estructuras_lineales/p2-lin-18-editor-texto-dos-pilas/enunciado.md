# Editor de texto con cursor mediante dos pilas

Implementá en el paquete `ar.unrn` la clase `EditorTexto` usando dos pilas de caracteres (`Deque<Character>`): una para el texto a la izquierda del cursor y otra para el texto a la derecha del cursor.

## Requisitos

- `public void escribir(char c)`: inserta el carácter en la posición actual del cursor (a la izquierda).
- `public boolean borrar()`: elimina el carácter inmediatamente a la izquierda del cursor (backspace). Devuelve `true` si borró, `false` si el cursor estaba al inicio.
- `public boolean moverIzquierda()`: mueve el cursor una posición a la izquierda. Devuelve `true` si pudo moverse, `false` si ya estaba al principio.
- `public boolean moverDerecha()`: mueve el cursor una posición a la derecha. Devuelve `true` si pudo moverse, `false` si ya estaba al final.
- `public int posicionCursor()`: devuelve el índice actual del cursor (cantidad de caracteres a la izquierda).
- `public String contenido()`: devuelve el texto completo actual sin modificar el estado del editor.
