package ar.unrn;

public class ColaVaciaException extends RuntimeException {
    public ColaVaciaException(String mensaje) {
        super(mensaje);
    }
}
