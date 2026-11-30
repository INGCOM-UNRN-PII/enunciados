package ar.unrn.secuencias.interfaces;

/**
 * Operación encapsulada en el patrón Visitor.
 *
 * <h3>Contrato del Visitante</h3>
 * <ul>
 *   <li><b>Acumulación:</b> El visitante es responsable de mantener el estado
 *       intermedio durante el recorrido.</li>
 *   <li><b>Resiliencia:</b> DEBE manejar adecuadamente los elementos {@code null}
 *       recibidos, evitando fallos de ejecución.</li>
 *   <li><b>Finalidad:</b> El método {@link #resultado()} debe ser consultado
 *       únicamente tras finalizar el recorrido completo de la estructura.</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos a visitar.
 * @param <R> Tipo del resultado producido.
 */
public interface Visitor<T, R> {
    /**
     * Procesa un elemento individual de la estructura.
     *
     * @param elemento Instancia a procesar (puede ser {@code null}).
     */
    void visita(T elemento);

    /**
     * Retorna el producto final de la operación.
     *
     * @return Resultado acumulado.
     */
    R resultado();
}