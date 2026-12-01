# Pila con consulta de mínimo en O(1)

Implementá en el paquete `ar.unrn` la clase `PilaConMinimo<T extends Comparable<T>>` que soporte las operaciones clásicas de pila y además permita obtener el elemento mínimo actual en tiempo **O(1)**.

## Requisitos

- `public void apilar(T elemento)`: apila el elemento. Si es `null`, lanza `IllegalArgumentException`.
- `public T desapilar()`: desapila y devuelve el tope. Si está vacía, lanza `NoSuchElementException`.
- `public T tope()`: devuelve el tope sin desapilar. Si está vacía, lanza `NoSuchElementException`.
- `public T minimo()`: devuelve el elemento mínimo actual de la pila en O(1). Si está vacía, lanza `NoSuchElementException`.
- `public boolean estaVacia()`
- `public int tamanio()`

## Caso borde

Si el mínimo actual aparece duplicado en la pila y se desapila una ocurrencia, `minimo()` debe seguir devolviendo ese valor mientras quede al menos otra ocurrencia.
