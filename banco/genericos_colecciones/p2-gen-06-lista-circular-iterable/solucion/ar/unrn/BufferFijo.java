package ar.unrn;

import java.util.Iterator;
import java.util.NoSuchElementException;

public class BufferFijo<T> implements Iterable<T> {
    private final Object[] datos;
    private int inicio = 0;
    private int cantidad = 0;

    public BufferFijo(int capacidad) {
        if (capacidad <= 0) throw new IllegalArgumentException("Capacidad positiva");
        this.datos = new Object[capacidad];
    }

    public void agregar(T elemento) {
        if (elemento == null) throw new IllegalArgumentException("Elemento nulo");
        int pos = (inicio + cantidad) % datos.length;
        datos[pos] = elemento;
        if (cantidad < datos.length) {
            cantidad++;
        } else {
            inicio = (inicio + 1) % datos.length;
        }
    }

    public int tamanio() { return cantidad; }

    @Override
    public Iterator<T> iterator() {
        return new Iterator<>() {
            private int vistos = 0;

            @Override
            public boolean hasNext() {
                return vistos < cantidad;
            }

            @Override
            @SuppressWarnings("unchecked")
            public T next() {
                if (!hasNext()) throw new NoSuchElementException();
                T elem = (T) datos[(inicio + vistos) % datos.length];
                vistos++;
                return elem;
            }
        };
    }
}
