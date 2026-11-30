package ar.unrn.lineales.excepciones;

/**
 * Señala un acceso a una posición lógica inválida.
 */
public class IndiceFueraDeRangoException extends EstructuraLinealException {

    @java.io.Serial
    private static final long serialVersionUID = 1L;

    /**
     * Construye una excepción con el detalle del índice inválido.
     *
     * @param indice índice solicitado.
     * @param largo largo actual de la estructura.
     */
    public IndiceFueraDeRangoException(int indice, int largo) {
        super(String.format(
                "Índice fuera de rango: %d. Largo actual: %d.",
                indice,
                largo));
    }

    /**
     * Construye una excepción con mensaje.
     *
     * @param message descripción del error.
     */
    public IndiceFueraDeRangoException(String message) {
        super(message);
    }

    /**
     * Construye una excepción con mensaje y causa.
     *
     * @param message descripción del error.
     * @param cause causa original.
     */
    public IndiceFueraDeRangoException(String message, Throwable cause) {
        super(message, cause);
    }
}
