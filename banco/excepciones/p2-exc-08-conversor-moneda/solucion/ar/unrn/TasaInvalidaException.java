package ar.unrn;

public class TasaInvalidaException extends RuntimeException {
    public TasaInvalidaException(String mensaje) {
        super(mensaje);
    }
}
