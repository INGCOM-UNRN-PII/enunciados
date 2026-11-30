package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ListaDoble<T> {
    private static class Nodo<T> {
        final T dato;
        Nodo<T> anterior;
        Nodo<T> siguiente;

        Nodo(T dato) {
            this.dato = dato;
        }
    }

    private Nodo<T> cabeza;
    private Nodo<T> cola;
    private int cantidad;

    public void agregarInicio(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            nuevo.siguiente = cabeza;
            cabeza.anterior = nuevo;
            cabeza = nuevo;
        }
        cantidad++;
    }

    public void agregarFin(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        Nodo<T> nuevo = new Nodo<>(elemento);
        if (estaVacia()) {
            cabeza = nuevo;
            cola = nuevo;
        } else {
            cola.siguiente = nuevo;
            nuevo.anterior = cola;
            cola = nuevo;
        }
        cantidad++;
    }

    public T eliminarInicio() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista está vacía");
        }
        T dato = cabeza.dato;
        cabeza = cabeza.siguiente;
        if (cabeza == null) {
            cola = null;
        } else {
            cabeza.anterior = null;
        }
        cantidad--;
        return dato;
    }

    public T eliminarFin() {
        if (estaVacia()) {
            throw new IllegalStateException("La lista está vacía");
        }
        T dato = cola.dato;
        cola = cola.anterior;
        if (cola == null) {
            cabeza = null;
        } else {
            cola.siguiente = null;
        }
        cantidad--;
        return dato;
    }

    public T obtener(int indice) {
        if (indice < 0 || indice >= cantidad) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        Nodo<T> actual;
        if (indice < cantidad / 2) {
            actual = cabeza;
            for (int i = 0; i < indice; i++) {
                actual = actual.siguiente;
            }
        } else {
            actual = cola;
            for (int i = cantidad - 1; i > indice; i--) {
                actual = actual.anterior;
            }
        }
        return actual.dato;
    }

    public List<T> recorrerAdelante() {
        List<T> res = new ArrayList<>(cantidad);
        Nodo<T> actual = cabeza;
        while (actual != null) {
            res.add(actual.dato);
            actual = actual.siguiente;
        }
        return res;
    }

    public List<T> recorrerAtras() {
        List<T> res = new ArrayList<>(cantidad);
        Nodo<T> actual = cola;
        while (actual != null) {
            res.add(actual.dato);
            actual = actual.anterior;
        }
        return res;
    }

    public int tamanio() {
        return cantidad;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }
}
