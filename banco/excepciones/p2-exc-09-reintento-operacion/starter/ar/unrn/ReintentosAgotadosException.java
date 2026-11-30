package ar.unrn;

public class ReintentosAgotadosException extends Exception {
    private final int intentosRealizados;

    public ReintentosAgotadosException(int intentosRealizados, Throwable ultimaCausa) {
        super("Se agotaron los " + intentosRealizados + " reintentos", ultimaCausa);
        this.intentosRealizados = intentosRealizados;
    }

    public int intentosRealizados() {
        return intentosRealizados;
    }
}
