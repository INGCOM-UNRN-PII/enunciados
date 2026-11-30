package ar.unrn;

import java.util.ArrayDeque;
import java.util.Queue;

public class ColaAcotada<T> {
    private final int capacidad;
    private final Queue<T> datos = new ArrayDeque<>();

    public ColaAcotada(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad debe ser positiva");
        }
        this.capacidad = capacidad;
    }

    public void encolar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("Elemento nulo");
        }
        if (datos.size() >= capacidad) {
            throw new ColaLlenaException("La cola está llena");
        }
        datos.add(elemento);
    }

    public T desencolar() {
        if (datos.isEmpty()) {
            throw new ColaVaciaException("La cola está vacía");
        }
        return datos.remove();
    }

    public int cantidad() {
        return datos.size();
    }

    public int capacidad() {
        return capacidad;
    }
}
