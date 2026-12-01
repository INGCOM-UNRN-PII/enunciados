package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class PilaConMinimo<T extends Comparable<T>> {
    private final Deque<T> datos = new ArrayDeque<>();
    private final Deque<T> minimos = new ArrayDeque<>();

    public void apilar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        datos.push(elemento);
        if (minimos.isEmpty() || elemento.compareTo(minimos.peek()) <= 0) {
            minimos.push(elemento);
        }
    }

    public T desapilar() {
        if (datos.isEmpty()) {
            throw new NoSuchElementException("La pila está vacía");
        }
        T valor = datos.pop();
        if (valor.equals(minimos.peek())) {
            minimos.pop();
        }
        return valor;
    }

    public T tope() {
        if (datos.isEmpty()) {
            throw new NoSuchElementException("La pila está vacía");
        }
        return datos.peek();
    }

    public T minimo() {
        if (minimos.isEmpty()) {
            throw new NoSuchElementException("La pila está vacía");
        }
        return minimos.peek();
    }

    public boolean estaVacia() {
        return datos.isEmpty();
    }

    public int tamanio() {
        return datos.size();
    }
}
