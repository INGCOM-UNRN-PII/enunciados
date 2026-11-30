package ar.unrn.lineales.excepciones;

/**
 * Señala una operación inválida sobre una estructura sin elementos.
 */
public class EstructuraVaciaException extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con mensaje por defecto.
     */
    public EstructuraVaciaException() {
        super("La estructura lineal está vacía.");
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public EstructuraVaciaException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public EstructuraVaciaException(String message, Throwable cause) {
        super(message, cause);
    }
}
