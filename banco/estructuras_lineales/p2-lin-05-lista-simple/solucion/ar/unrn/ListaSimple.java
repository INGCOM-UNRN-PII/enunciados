package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ListaSimple<T> {
    private static class Nodo<T> {
        final T dato;
        Nodo<T> siguiente;

        Nodo(T dato, Nodo<T> siguiente) {
            this.dato = dato;
            this.siguiente = siguiente;
        }
    }

    private Nodo<T> cabeza;
    private int cantidad;

    public void agregarAlInicio(T elemento) {
        validarElemento(elemento);
        cabeza = new Nodo<>(elemento, cabeza);
        cantidad++;
    }

    public void agregarAlFinal(T elemento) {
        validarElemento(elemento);
        Nodo<T> nuevo = new Nodo<>(elemento, null);
        if (cabeza == null) {
            cabeza = nuevo;
        } else {
            Nodo<T> actual = cabeza;
            while (actual.siguiente != null) {
                actual = actual.siguiente;
            }
            actual.siguiente = nuevo;
        }
        cantidad++;
    }

    public void insertarEn(int indice, T elemento) {
        validarElemento(elemento);
        if (indice < 0 || indice > cantidad) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
        if (indice == 0) {
            agregarAlInicio(elemento);
            return;
        }
        Nodo<T> anterior = nodoEn(indice - 1);
        anterior.siguiente = new Nodo<>(elemento, anterior.siguiente);
        cantidad++;
    }

    public T obtener(int indice) {
        validarIndiceExistente(indice);
        return nodoEn(indice).dato;
    }

    public T eliminarEn(int indice) {
        validarIndiceExistente(indice);
        T eliminado;
        if (indice == 0) {
            eliminado = cabeza.dato;
            cabeza = cabeza.siguiente;
        } else {
            Nodo<T> anterior = nodoEn(indice - 1);
            eliminado = anterior.siguiente.dato;
            anterior.siguiente = anterior.siguiente.siguiente;
        }
        cantidad--;
        return eliminado;
    }

    public boolean contiene(T elemento) {
        Nodo<T> actual = cabeza;
        while (actual != null) {
            if (Objects.equals(actual.dato, elemento)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public int tamanio() {
        return cantidad;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public List<T> aListaJava() {
        List<T> resultado = new ArrayList<>(cantidad);
        Nodo<T> actual = cabeza;
        while (actual != null) {
            resultado.add(actual.dato);
            actual = actual.siguiente;
        }
        return resultado;
    }

    private void validarElemento(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
    }

    private void validarIndiceExistente(int indice) {
        if (indice < 0 || indice >= cantidad) {
            throw new IndexOutOfBoundsException("Índice fuera de rango: " + indice);
        }
    }

    private Nodo<T> nodoEn(int indice) {
        Nodo<T> actual = cabeza;
        for (int i = 0; i < indice; i++) {
            actual = actual.siguiente;
        }
        return actual;
    }
}
