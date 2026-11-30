package ar.unrn;

/**
 * Excepción lanzada cuando ocurre un error aritmético específico en las operaciones de la calculadora.
 *
 * <p>Por ejemplo, esta excepción puede lanzarse al intentar realizar una división por cero
 * o cuando el resultado de una operación excede los límites representables.</p>
 */
public class ErrorAritmeticoException extends CalculadoraException {

    /**
     * Identificador único para la serialización de la clase.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva instancia de {@code ErrorAritmeticoException} con un mensaje detallado.
     *
     * @param message El mensaje que describe la causa del error aritmético.
     */
    public ErrorAritmeticoException(String message) {
        super(message);
    }
}
