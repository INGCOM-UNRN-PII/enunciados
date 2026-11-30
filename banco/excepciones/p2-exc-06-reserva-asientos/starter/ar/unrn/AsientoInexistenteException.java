package ar.unrn;

public class AsientoInexistenteException extends RuntimeException {
    public AsientoInexistenteException(String mensaje) {
        super(mensaje);
    }
}
