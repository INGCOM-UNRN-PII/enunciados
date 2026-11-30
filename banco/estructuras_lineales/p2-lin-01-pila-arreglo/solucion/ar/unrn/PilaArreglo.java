package ar.unrn;

import java.util.Arrays;

public class PilaArreglo<T> {
    private static final int CAPACIDAD_DEFECTO = 8;
    private Object[] elementos;
    private int tope;

    public PilaArreglo() {
        this(CAPACIDAD_DEFECTO);
    }

    public PilaArreglo(int capacidadInicial) {
        if (capacidadInicial <= 0) {
            throw new IllegalArgumentException("La capacidad inicial debe ser positiva");
        }
        this.elementos = new Object[capacidadInicial];
        this.tope = 0;
    }

    public void apilar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        if (tope == elementos.length) {
            elementos = Arrays.copyOf(elementos, elementos.length * 2);
        }
        elementos[tope++] = elemento;
    }

    @SuppressWarnings("unchecked")
    public T desapilar() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        T valor = (T) elementos[--tope];
        elementos[tope] = null;
        return valor;
    }

    @SuppressWarnings("unchecked")
    public T cima() {
        if (estaVacia()) {
            throw new IllegalStateException("La pila está vacía");
        }
        return (T) elementos[tope - 1];
    }

    public boolean estaVacia() {
        return tope == 0;
    }

    public int tamanio() {
        return tope;
    }

    public int capacidadActual() {
        return elementos.length;
    }
}
