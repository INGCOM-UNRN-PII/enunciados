package ar.unrn;

public class RecortadorPicos extends TransformadorSenial {
    private final double limite;

    public RecortadorPicos(double limite) {
        if (limite <= 0) {
            throw new IllegalArgumentException("El límite debe ser positivo");
        }
        this.limite = limite;
    }

    @Override
    protected double[] procesar(double[] copia) {
        for (int i = 0; i < copia.length; i++) {
            if (copia[i] > limite) {
                copia[i] = limite;
            } else if (copia[i] < -limite) {
                copia[i] = -limite;
            }
        }
        return copia;
    }
}
