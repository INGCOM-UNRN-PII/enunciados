package ar.unrn.lineales.excepciones;

/**
 * Señala un intento de mutación sobre una estructura protegida.
 */
public class EstructuraNoModificableException
        extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con mensaje por defecto.
     */
    public EstructuraNoModificableException() {
        super("La estructura es de solo lectura o está bloqueada.");
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public EstructuraNoModificableException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public EstructuraNoModificableException(String message, Throwable cause) {
        super(message, cause);
    }
}
