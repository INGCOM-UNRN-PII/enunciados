package ar.unrn;

public class NormalizadorMax extends TransformadorSenial {
    @Override
    protected double[] procesar(double[] copia) {
        double maxAbs = 0.0;
        for (double v : copia) {
            maxAbs = Math.max(maxAbs, Math.abs(v));
        }
        if (maxAbs == 0.0) {
            return copia;
        }
        for (int i = 0; i < copia.length; i++) {
            copia[i] /= maxAbs;
        }
        return copia;
    }
}
