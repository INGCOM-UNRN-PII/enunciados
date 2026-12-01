package ar.unrn;

public abstract class TransformadorSenial {
    public final double[] transformar(double[] muestras) {
        throw new UnsupportedOperationException("Completar");
    }

    protected abstract double[] procesar(double[] copia);
}
