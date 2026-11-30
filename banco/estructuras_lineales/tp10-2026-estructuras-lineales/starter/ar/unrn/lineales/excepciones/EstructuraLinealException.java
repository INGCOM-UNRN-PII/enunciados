package ar.unrn.lineales.excepciones;

import ar.unrn.excepciones.UNRNRuntimeException;

/**
 * Excepción base del dominio de estructuras lineales.
 */
public class EstructuraLinealException extends UNRNRuntimeException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción sin mensaje.
     */
    public EstructuraLinealException() {
        super();
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public EstructuraLinealException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public EstructuraLinealException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Construye una excepción con causa.
     *
     * @param cause causa original.
     */
    public EstructuraLinealException(Throwable cause) {
        super(cause);
    }
}
