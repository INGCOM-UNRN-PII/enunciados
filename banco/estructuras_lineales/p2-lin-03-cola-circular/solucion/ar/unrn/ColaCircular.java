package ar.unrn;

public class ColaCircular<T> {
    private final Object[] datos;
    private int frente;
    private int fin;
    private int cantidad;

    public ColaCircular(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser mayor a cero");
        }
        this.datos = new Object[capacidad];
        this.frente = 0;
        this.fin = 0;
        this.cantidad = 0;
    }

    public void encolar(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        if (estaLlena()) {
            throw new IllegalStateException("La cola está llena");
        }
        datos[fin] = elemento;
        fin = (fin + 1) % datos.length;
        cantidad++;
    }

    @SuppressWarnings("unchecked")
    public T desencolar() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        T valor = (T) datos[frente];
        datos[frente] = null;
        frente = (frente + 1) % datos.length;
        cantidad--;
        return valor;
    }

    @SuppressWarnings("unchecked")
    public T frente() {
        if (estaVacia()) {
            throw new IllegalStateException("La cola está vacía");
        }
        return (T) datos[frente];
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    public boolean estaLlena() {
        return cantidad == datos.length;
    }

    public int tamanio() {
        return cantidad;
    }

    public int capacidad() {
        return datos.length;
    }
}
