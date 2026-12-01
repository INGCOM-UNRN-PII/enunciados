package ar.unrn;

import java.util.Arrays;

public abstract class TransformadorSenial {
    public final double[] transformar(double[] muestras) {
        if (muestras == null || muestras.length == 0) {
            throw new IllegalArgumentException("Las muestras no pueden ser nulas ni vacías");
        }
        double[] copia = Arrays.copyOf(muestras, muestras.length);
        return procesar(copia);
    }

    protected abstract double[] procesar(double[] copia);
}
