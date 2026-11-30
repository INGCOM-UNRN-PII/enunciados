package ar.unrn;

/**
 * Excepción lanzada cuando se ha superado el número máximo de intentos permitidos
 * en una operación del sistema.
 *
 * <p>Esta excepción es de tipo checked, por lo que debe ser capturada o declarada
 * en la cláusula throws de los métodos que puedan lanzarla.</p>
 */
public class NoMasIntentosException extends Exception {

    /**
     * Identificador único para la serialización de la clase.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva instancia de {@code NoMasIntentosException} con
     * un mensaje detallado.
     *
     * @param message El mensaje que describe la causa de la excepción
     */
    public NoMasIntentosException(String message) {
        super(message);
    }
}
