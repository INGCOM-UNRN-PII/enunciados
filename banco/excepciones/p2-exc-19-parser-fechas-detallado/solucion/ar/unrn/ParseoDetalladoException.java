package ar.unrn;

public class ParseoDetalladoException extends Exception {
    private final int numeroLinea;
    private final String campo;

    public ParseoDetalladoException(int numeroLinea, String campo, String mensaje, Throwable causa) {
        super("Línea " + numeroLinea + " [" + campo + "]: " + mensaje, causa);
        this.numeroLinea = numeroLinea;
        this.campo = campo;
    }

    public int numeroLinea() {
        return numeroLinea;
    }

    public String campo() {
        return campo;
    }
}
