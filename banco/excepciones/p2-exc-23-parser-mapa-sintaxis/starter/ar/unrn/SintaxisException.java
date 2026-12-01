package ar.unrn;

public class SintaxisException extends Exception {
    public SintaxisException(int posicion, String mensaje) {
        super("Error de sintaxis en posición " + posicion + ": " + mensaje);
        throw new UnsupportedOperationException("Completar");
    }

    public int posicion() {
        throw new UnsupportedOperationException("Completar");
    }
}
