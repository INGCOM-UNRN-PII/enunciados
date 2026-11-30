package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class Pila<T> {
    private final List<T> elementos = new ArrayList<>();

    public void apilar(T elemento) {
        if (elemento == null) throw new IllegalArgumentException("Elemento nulo no permitido");
        elementos.add(elemento);
    }

    public T desapilar() {
        if (estaVacia()) throw new PilaVaciaException("La pila está vacía");
        return elementos.remove(elementos.size() - 1);
    }

    public T cima() {
        if (estaVacia()) throw new PilaVaciaException("La pila está vacía");
        return elementos.get(elementos.size() - 1);
    }

    public boolean estaVacia() { return elementos.isEmpty(); }
    public int tamanio() { return elementos.size(); }
}
