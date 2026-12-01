package ar.unrn;

public class SintaxisException extends Exception {
    private final int posicion;

    public SintaxisException(int posicion, String mensaje) {
        super("Error de sintaxis en posición " + posicion + ": " + mensaje);
        this.posicion = posicion;
    }

    public int posicion() {
        return posicion;
    }
}
