package ar.unrn;

public class TransaccionException extends Exception {
    public TransaccionException(String mensaje) {
        super(mensaje);
    }

    public TransaccionException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
