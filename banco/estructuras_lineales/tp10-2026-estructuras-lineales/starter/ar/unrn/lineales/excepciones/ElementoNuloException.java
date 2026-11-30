package ar.unrn.lineales.excepciones;

/**
 * Señala la inserción o reemplazo de un valor nulo no permitido.
 */
public class ElementoNuloException extends ElementoInvalidoException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con mensaje por defecto.
     */
    public ElementoNuloException() {
        super("No se permiten elementos nulos en esta estructura.");
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public ElementoNuloException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public ElementoNuloException(String message, Throwable cause) {
        super(message, cause);
    }
}
