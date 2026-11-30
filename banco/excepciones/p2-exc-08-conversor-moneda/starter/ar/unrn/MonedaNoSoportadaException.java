package ar.unrn;

public class MonedaNoSoportadaException extends Exception {
    public MonedaNoSoportadaException(String mensaje) {
        super(mensaje);
    }
}
