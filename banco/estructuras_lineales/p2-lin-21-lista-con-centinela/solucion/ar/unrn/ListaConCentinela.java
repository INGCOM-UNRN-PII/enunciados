package ar.unrn;

import java.util.NoSuchElementException;

public class ListaConCentinela<T> {

    private static final class Nodo<T> {
        final T valor;
        Nodo<T> anterior;
        Nodo<T> siguiente;

        Nodo(T valor) {
            this.valor = valor;
        }
    }

    private final Nodo<T> centinela;
    private int tamanio;

    public ListaConCentinela() {
        this.centinela = new Nodo<>(null);
        this.centinela.anterior = this.centinela;
        this.centinela.siguiente = this.centinela;
    }

    public void agregarPrimero(T elemento) {
        insertarEntre(elemento, centinela, centinela.siguiente);
    }

    public void agregarUltimo(T elemento) {
        insertarEntre(elemento, centinela.anterior, centinela);
    }

    public T eliminarPrimero() {
        if (estaVacia()) {
            throw new NoSuchElementException("Lista vacía");
        }
        return desvincular(centinela.siguiente);
    }

    public T eliminarUltimo() {
        if (estaVacia()) {
            throw new NoSuchElementException("Lista vacía");
        }
        return desvincular(centinela.anterior);
    }

    public boolean contiene(T elemento) {
        if (elemento == null) {
            return false;
        }
        Nodo<T> actual = centinela.siguiente;
        while (actual != centinela) {
            if (actual.valor.equals(elemento)) {
                return true;
            }
            actual = actual.siguiente;
        }
        return false;
    }

    public int tamanio() {
        return tamanio;
    }

    public boolean estaVacia() {
        return tamanio == 0;
    }

    private void insertarEntre(T elemento, Nodo<T> prev, Nodo<T> next) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        Nodo<T> nuevo = new Nodo<>(elemento);
        nuevo.anterior = prev;
        nuevo.siguiente = next;
        prev.siguiente = nuevo;
        next.anterior = nuevo;
        tamanio++;
    }

    private T desvincular(Nodo<T> nodo) {
        nodo.anterior.siguiente = nodo.siguiente;
        nodo.siguiente.anterior = nodo.anterior;
        tamanio--;
        return nodo.valor;
    }
}
