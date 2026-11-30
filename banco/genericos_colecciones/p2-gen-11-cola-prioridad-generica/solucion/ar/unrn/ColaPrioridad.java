package ar.unrn;

import java.util.Comparator;
import java.util.NoSuchElementException;
import java.util.Objects;
import java.util.PriorityQueue;

public class ColaPrioridad<T> {
    private final PriorityQueue<T> cola;

    public ColaPrioridad(Comparator<? super T> comparador) {
        Objects.requireNonNull(comparador, "Comparador obligatorio");
        this.cola = new PriorityQueue<>(comparador);
    }

    public void encolar(T elemento) {
        if (elemento == null) throw new IllegalArgumentException("Elemento nulo no permitido");
        cola.add(elemento);
    }

    public T desencolar() {
        if (cola.isEmpty()) throw new NoSuchElementException("Cola vacía");
        return cola.poll();
    }

    public T siguiente() {
        if (cola.isEmpty()) throw new NoSuchElementException("Cola vacía");
        return cola.peek();
    }

    public boolean estaVacia() { return cola.isEmpty(); }
    public int tamanio() { return cola.size(); }
}
