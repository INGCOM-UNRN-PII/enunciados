package ar.unrn;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.NoSuchElementException;

public class ColaConDosPilas<T> {
    private final Deque<T> entrada = new ArrayDeque<>();
    private final Deque<T> salida = new ArrayDeque<>();

    public void encolar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("El elemento no puede ser nulo");
        }
        entrada.push(elemento);
    }

    public T desencolar() {
        asegurarSalida();
        return salida.pop();
    }

    public T frente() {
        asegurarSalida();
        return salida.peek();
    }

    public boolean estaVacia() {
        return entrada.isEmpty() && salida.isEmpty();
    }

    public int tamanio() {
        return entrada.size() + salida.size();
    }

    private void asegurarSalida() {
        if (estaVacia()) {
            throw new NoSuchElementException("La cola está vacía");
        }
        if (salida.isEmpty()) {
            while (!entrada.isEmpty()) {
                salida.push(entrada.pop());
            }
        }
    }
}
