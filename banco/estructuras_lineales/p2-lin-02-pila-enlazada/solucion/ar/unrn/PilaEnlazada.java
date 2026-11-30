package ar.unrn;

public class PilaEnlazada<T> {
    private static class Nodo<T> {
        final T dato;
        final Nodo<T> siguiente;

        Nodo(T dato, Nodo<T> siguiente) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
    }

    private Nodo<T> tope;
    private int cantidad;

    public PilaEnlazada() {
        this.tope = null;
        this.cantidad = 0;
    }

    public void apilar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        tope = new Nodo<>(elemento, tope);
        cantidad++;
    }

    public T desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T dato = tope.dato;
        tope = tope.siguiente;
        cantidad--;
        return dato;
    }

    public T cima() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return tope.dato;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public int tamanio() {
        return cantidad;
    }

    public void limpiar() {
        tope = null;
        cantidad = 0;
    }
}
