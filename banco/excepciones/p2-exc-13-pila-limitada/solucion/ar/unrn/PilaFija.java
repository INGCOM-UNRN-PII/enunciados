package ar.unrn;

public class PilaFija {
    private final int[] datos;
    private int tope = 0;

    public PilaFija(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("Capacidad inválida");
        }
        this.datos = new int[capacidad];
    }

    public void apilar(int valor) {
        if (tope == datos.length) {
            throw new DesbordamientoPilaException("Pila llena");
        }
        datos[tope++] = valor;
    }

    public int desapilar() {
        if (tope == 0) {
            throw new PilaVaciaException("Pila vacía");
        }
        return datos[--tope];
    }

    public int cima() {
        if (tope == 0) {
            throw new PilaVaciaException("Pila vacía");
        }
        return datos[tope - 1];
    }

    public int tamano() {
        return tope;
    }
}
