package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class BufferMetricas {
    private final double[] buffer;
    private int inicio;
    private int cantidad;

    public BufferMetricas(int capacidad) {
        if (capacidad <= 0) {
            throw new IllegalArgumentException("La capacidad debe ser positiva");
        }
        this.buffer = new double[capacidad];
        this.inicio = 0;
        this.cantidad = 0;
    }

    public void registrar(double valor) {
        if (Double.isNaN(valor) || Double.isInfinite(valor)) {
            throw new IllegalArgumentException("El valor debe ser finito");
        }
        if (cantidad < buffer.length) {
            int pos = (inicio + cantidad) % buffer.length;
            buffer[pos] = valor;
            cantidad++;
        } else {
            buffer[inicio] = valor;
            inicio = (inicio + 1) % buffer.length;
        }
    }

    public double promedio() {
        verificarNoVacio();
        double suma = 0.0;
        for (int i = 0; i < cantidad; i++) {
            suma += buffer[(inicio + i) % buffer.length];
        }
        return suma / cantidad;
    }

    public double maximo() {
        verificarNoVacio();
        double max = buffer[inicio];
        for (int i = 1; i < cantidad; i++) {
            double v = buffer[(inicio + i) % buffer.length];
            if (v > max) {
                max = v;
            }
        }
        return max;
    }

    public double minimo() {
        verificarNoVacio();
        double min = buffer[inicio];
        for (int i = 1; i < cantidad; i++) {
            double v = buffer[(inicio + i) % buffer.length];
            if (v < min) {
                min = v;
            }
        }
        return min;
    }

    public int cantidadActual() {
        return cantidad;
    }

    public List<Double> ultimasMuestras() {
        List<Double> resultado = new ArrayList<>(cantidad);
        for (int i = 0; i < cantidad; i++) {
            resultado.add(buffer[(inicio + i) % buffer.length]);
        }
        return resultado;
    }

    private void verificarNoVacio() {
        if (cantidad == 0) {
            throw new IllegalStateException("No hay muestras registradas");
        }
    }
}
