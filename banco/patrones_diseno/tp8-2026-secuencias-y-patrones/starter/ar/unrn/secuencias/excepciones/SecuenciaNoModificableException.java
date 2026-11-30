package ar.unrn.secuencias.excepciones;

/**
 * Excepción lanzada cuando se intenta realizar una operación de modificación en una secuencia de solo lectura.
 * <p>
 * Para evitar esta excepción, no invoque métodos de modificación en secuencias que no lo permitan
 * o verifique si la secuencia es modificable antes de proceder.
 * </p>
 */
public class SecuenciaNoModificableException extends SecuenciaException {

    private static final long serialVersionUID = 1L;

    /**
     * Construye una nueva SecuenciaNoModificableException con el mensaje de detalle especificado.
     *
     * @param mensaje el mensaje de detalle.
     */
    public SecuenciaNoModificableException(String mensaje) {
        super(mensaje);
    }

    /**
     * Construye una nueva SecuenciaNoModificableException con un mensaje por defecto.
     */
    public SecuenciaNoModificableException() {
        super("La secuencia es de solo lectura y no puede ser modificada.");
    }

    /**
     * Construye una nueva SecuenciaNoModificableException con la causa especificada.
     *
     * @param cause la causa de la excepción.
     */
    public SecuenciaNoModificableException(Throwable cause) {
        super(cause);
    }

    /**
     * Construye una nueva SecuenciaNoModificableException con el mensaje de detalle y la causa especificados.
     *
     * @param mensaje el mensaje de detalle.
     * @param cause   la causa de la excepción.
     */
    public SecuenciaNoModificableException(String mensaje, Throwable cause) {
        super(mensaje, cause);
    }
}
