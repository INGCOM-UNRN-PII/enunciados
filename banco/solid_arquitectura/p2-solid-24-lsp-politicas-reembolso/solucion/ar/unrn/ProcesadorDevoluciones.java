package ar.unrn;

public class ProcesadorDevoluciones {
    public double procesar(PoliticaReembolso politica, double montoOriginal) {
        double r = politica.calcularReembolso(montoOriginal);
        if (r < 0 || r > montoOriginal) {
            throw new IllegalStateException("Violación de postcondición LSP");
        }
        return r;
    }
}
