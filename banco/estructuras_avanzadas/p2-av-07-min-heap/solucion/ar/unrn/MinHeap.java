package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class MinHeap<T extends Comparable<T>> {
    private final List<T> datos = new ArrayList<>();

    public MinHeap() {
    }

    public MinHeap(List<T> elementos) {
        if (elementos == null) {
            throw new IllegalArgumentException("La lista no puede ser nula");
        }
        for (T e : elementos) {
            if (e == null) {
                throw new IllegalArgumentException("No se permiten elementos nulos");
            }
            datos.add(e);
        }
        for (int i = (datos.size() / 2) - 1; i >= 0; i--) {
            hundir(i);
        }
    }

    public void insertar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        datos.add(elemento);
        flotar(datos.size() - 1);
    }

    public T extraerMinimo() {
        if (estaVacio()) {
            throw new IllegalStateException("El heap está vacío");
        }
        T min = datos.get(0);
        T ultimo = datos.remove(datos.size() - 1);
        if (!datos.isEmpty()) {
            datos.set(0, ultimo);
            hundir(0);
        }
        return min;
    }

    public T verMinimo() {
        if (estaVacio()) {
            throw new IllegalStateException("El heap está vacío");
        }
        return datos.get(0);
    }

    public int tamanio() {
        return datos.size();
    }

    public boolean estaVacio() {
        return datos.isEmpty();
    }

    private void flotar(int idx) {
        while (idx > 0) {
            int padre = (idx - 1) / 2;
            if (datos.get(idx).compareTo(datos.get(padre)) >= 0) {
                break;
            }
            intercambiar(idx, padre);
            idx = padre;
        }
    }

    private void hundir(int idx) {
        int n = datos.size();
        while (true) {
            int izq = 2 * idx + 1;
            int der = 2 * idx + 2;
            int menor = idx;
            if (izq < n && datos.get(izq).compareTo(datos.get(menor)) < 0) {
                menor = izq;
            }
            if (der < n && datos.get(der).compareTo(datos.get(menor)) < 0) {
                menor = der;
            }
            if (menor == idx) {
                break;
            }
            intercambiar(idx, menor);
            idx = menor;
        }
    }

    private void intercambiar(int i, int j) {
        T tmp = datos.get(i);
        datos.set(i, datos.get(j));
        datos.set(j, tmp);
    }
}
