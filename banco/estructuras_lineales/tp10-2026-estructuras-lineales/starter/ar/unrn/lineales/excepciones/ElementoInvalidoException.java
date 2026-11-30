package ar.unrn.lineales.excepciones;

/**
 * Señala un elemento que viola reglas de integridad o negocio.
 */
public class ElementoInvalidoException extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con mensaje por defecto.
     */
    public ElementoInvalidoException() {
        super("El elemento no cumple las reglas de la estructura.");
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public ElementoInvalidoException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public ElementoInvalidoException(String message, Throwable cause) {
        super(message, cause);
    }
}
