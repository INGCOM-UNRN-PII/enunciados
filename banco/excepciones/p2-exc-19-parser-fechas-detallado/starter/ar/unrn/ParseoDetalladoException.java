package ar.unrn;

public class ParseoDetalladoException extends Exception {
    public ParseoDetalladoException(int numeroLinea, String campo, String mensaje, Throwable causa) {
        super("Línea " + numeroLinea + " [" + campo + "]: " + mensaje, causa);
        throw new UnsupportedOperationException("Completar");
    }

    public int numeroLinea() {
        throw new UnsupportedOperationException("Completar");
    }

    public String campo() {
        throw new UnsupportedOperationException("Completar");
    }
}
