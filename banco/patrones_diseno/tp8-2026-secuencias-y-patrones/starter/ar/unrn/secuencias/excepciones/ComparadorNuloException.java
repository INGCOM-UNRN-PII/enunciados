package ar.unrn.secuencias.excepciones;

/**
 * Excepción lanzada cuando se proporciona un comparador nulo a un método que lo requiere.
 * <p>
 * Para evitar esta excepción, asegúrese de que el comparador pasado como argumento no sea {@code null}.
 * </p>
 */
public class ComparadorNuloException extends SecuenciaException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva ComparadorNuloException con el mensaje de detalle especificado.
     *
     * @param message el mensaje de detalle.
     */
    public ComparadorNuloException(String message) {
        super(message);
    }

    /**
     * Construye una nueva ComparadorNuloException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public ComparadorNuloException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva ComparadorNuloException con el mensaje de detalle y la causa especificados.
     *
     * @param message el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public ComparadorNuloException(String message, Throwable cause) {
        super(message, cause);
    }

}
