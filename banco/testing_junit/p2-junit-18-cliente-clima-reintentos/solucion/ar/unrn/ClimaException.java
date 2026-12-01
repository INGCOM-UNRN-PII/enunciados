package ar.unrn;

public class ClimaException extends Exception {
    public ClimaException(String mensaje) {
        super(mensaje);
    }

    public ClimaException(String mensaje, Throwable causa) {
        super(mensaje, causa);
    }
}
