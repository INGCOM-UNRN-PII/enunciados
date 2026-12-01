package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ListaAutoajustable<T> {

    private static final class Nodo<T> {
        final T valor;
        Nodo<T> siguiente;

        Nodo(T valor, Nodo<T> siguiente) {
            this.valor = valor;
            this.siguiente = siguiente;
        }
    }

    private Nodo<T> cabeza;
    private int tamanio;

    public void agregar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        if (cabeza == null) {
            cabeza = new Nodo<>(elemento, null);
            tamanio++;
            return;
        }
        Nodo<T> actual = cabeza;
        while (true) {
            if (actual.valor.equals(elemento)) {
                return;
            }
            if (actual.siguiente == null) {
                actual.siguiente = new Nodo<>(elemento, null);
                tamanio++;
                return;
            }
            actual = actual.siguiente;
        }
    }

    public boolean buscar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        if (cabeza == null) {
            return false;
        }
        if (cabeza.valor.equals(elemento)) {
            return true;
        }
        Nodo<T> anterior = cabeza;
        Nodo<T> actual = cabeza.siguiente;
        while (actual != null) {
            if (actual.valor.equals(elemento)) {
                anterior.siguiente = actual.siguiente;
                actual.siguiente = cabeza;
                cabeza = actual;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public boolean eliminar(T elemento) {
        if (elemento == null || cabeza == null) {
            return false;
        }
        if (cabeza.valor.equals(elemento)) {
            cabeza = cabeza.siguiente;
            tamanio--;
            return true;
        }
        Nodo<T> anterior = cabeza;
        Nodo<T> actual = cabeza.siguiente;
        while (actual != null) {
            if (actual.valor.equals(elemento)) {
                anterior.siguiente = actual.siguiente;
                tamanio--;
                return true;
            }
            anterior = actual;
            actual = actual.siguiente;
        }
        return false;
    }

    public List<T> aLista() {
        List<T> resultado = new ArrayList<>(tamanio);
        Nodo<T> actual = cabeza;
        while (actual != null) {
            resultado.add(actual.valor);
            actual = actual.siguiente;
        }
        return List.copyOf(resultado);
    }

    public int tamanio() {
        return tamanio;
    }
}
