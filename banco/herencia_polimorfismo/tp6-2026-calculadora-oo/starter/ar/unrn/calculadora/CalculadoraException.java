package ar.unrn.calculadora;

/**
 * Excepción lanzada cuando ocurre un error en las operaciones de la calculadora.
 *
 * <p>Esta excepción es de tipo {@code RuntimeException} porque los errores de cálculo
 * suelen ser el resultado de problemas de programación (como división por cero)
 * que deben corregirse en el código fuente.</p>
 */
public class CalculadoraException extends RuntimeException {

    /**
     * Identificador único para la serialización de la clase.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva instancia de {@code CalculadoraException} con un mensaje detallado.
     *
     * @param message El mensaje que describe la causa de la excepción.
     */
    public CalculadoraException(String message) {
        super(message);
    }
}
