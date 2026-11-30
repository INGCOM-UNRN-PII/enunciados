package ar.unrn.lineales.excepciones;

/**
 * Señala una operación fuera del alcance de una implementación concreta.
 */
public class OperacionNoSoportadaException extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con mensaje por defecto.
     */
    public OperacionNoSoportadaException() {
        super("La operación solicitada no está soportada.");
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public OperacionNoSoportadaException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public OperacionNoSoportadaException(String message, Throwable cause) {
        super(message, cause);
    }
}
