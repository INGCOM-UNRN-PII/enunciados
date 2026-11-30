package ar.unrn;

public class DequeCircular<T> {
    private Object[] datos;
    private int frente;
    private int cantidad;

    public DequeCircular() {
        this.datos = new Object[4];
        this.frente = 0;
        this.cantidad = 0;
    }

    public void agregarFrente(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        asegurarCapacidad();
        frente = (frente - 1 + datos.length) % datos.length;
        datos[frente] = elemento;
        cantidad++;
    }

    public void agregarFondo(T elemento) {
        if (elemento == null) {
            throw new IllegalArgumentException("No se permiten elementos nulos");
        }
        asegurarCapacidad();
        int fondo = (frente + cantidad) % datos.length;
        datos[fondo] = elemento;
        cantidad++;
    }

    @SuppressWarnings("unchecked")
    public T quitarFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("El deque está vacío");
        }
        T valor = (T) datos[frente];
        datos[frente] = null;
        frente = (frente + 1) % datos.length;
        cantidad--;
        return valor;
    }

    @SuppressWarnings("unchecked")
    public T quitarFondo() {
        if (estaVacia()) {
            throw new IllegalStateException("El deque está vacío");
        }
        int indiceFondo = (frente + cantidad - 1) % datos.length;
        T valor = (T) datos[indiceFondo];
        datos[indiceFondo] = null;
        cantidad--;
        return valor;
    }

    @SuppressWarnings("unchecked")
    public T verFrente() {
        if (estaVacia()) {
            throw new IllegalStateException("El deque está vacío");
        }
        return (T) datos[frente];
    }

    @SuppressWarnings("unchecked")
    public T verFondo() {
        if (estaVacia()) {
            throw new IllegalStateException("El deque está vacío");
        }
        int indiceFondo = (frente + cantidad - 1) % datos.length;
        return (T) datos[indiceFondo];
    }

    public int tamanio() {
        return cantidad;
    }

    public boolean estaVacia() {
        return cantidad == 0;
    }

    private void asegurarCapacidad() {
        if (cantidad < datos.length) {
            return;
        }
        Object[] nuevo = new Object[datos.length * 2];
        for (int i = 0; i < cantidad; i++) {
            nuevo[i] = datos[(frente + i) % datos.length];
        }
        datos = nuevo;
        frente = 0;
    }
}
