package ar.unrn;

/**
 * Excepción lanzada cuando ocurre un error en las operaciones relacionadas con arreglos.
 *
 * <p>Esta excepción es de tipo checked, por lo que debe ser capturada o declarada
 * en la cláusula throws de los métodos que puedan lanzarla.</p>
 */
public class ArregloException extends Exception {

    /**
     * Identificador único para la serialización de la clase.
     */
    private static final long serialVersionUID = 1L;

    /**
     * Crea una nueva instancia de {@code ArregloException} con un mensaje detallado.
     *
     * @param message El mensaje que describe la causa de la excepción.
     */
    public ArregloException(String message) {
        super(message);
    }
}
