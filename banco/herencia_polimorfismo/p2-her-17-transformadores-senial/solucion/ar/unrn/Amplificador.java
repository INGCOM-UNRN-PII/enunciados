package ar.unrn;

public class Amplificador extends TransformadorSenial {
    private final double ganancia;

    public Amplificador(double ganancia) {
        if (ganancia <= 0) {
            throw new IllegalArgumentException("La ganancia debe ser positiva");
        }
        this.ganancia = ganancia;
    }

    @Override
    protected double[] procesar(double[] copia) {
        for (int i = 0; i < copia.length; i++) {
            copia[i] *= ganancia;
        }
        return copia;
    }
}
