package ar.unrn.lineales.excepciones;

/**
 * Señala que la estructura alcanzó su capacidad máxima admitida.
 */
public class CapacidadExcedidaException extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con detalle de la capacidad.
     *
     * @param capacidadMaxima capacidad máxima configurada.
     */
    public CapacidadExcedidaException(int capacidadMaxima) {
        super(String.format(
                "La estructura alcanzó su capacidad máxima: %d.",
                capacidadMaxima));
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public CapacidadExcedidaException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public CapacidadExcedidaException(String message, Throwable cause) {
        super(message, cause);
    }
}
