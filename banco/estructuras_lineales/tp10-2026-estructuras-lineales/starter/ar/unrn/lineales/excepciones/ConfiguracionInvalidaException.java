package ar.unrn.lineales.excepciones;

/**
 * Señala una configuración incompatible o incompleta.
 */
public class ConfiguracionInvalidaException extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con mensaje por defecto.
     */
    public ConfiguracionInvalidaException() {
        super("La configuración de la estructura es inválida.");
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public ConfiguracionInvalidaException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public ConfiguracionInvalidaException(String message, Throwable cause) {
        super(message, cause);
    }
}
