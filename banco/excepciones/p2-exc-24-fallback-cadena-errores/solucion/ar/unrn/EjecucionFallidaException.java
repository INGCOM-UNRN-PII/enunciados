package ar.unrn;

public class EjecucionFallidaException extends Exception {
    public EjecucionFallidaException(String mensaje) {
        super(mensaje);
    }

    public EjecucionFallidaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
