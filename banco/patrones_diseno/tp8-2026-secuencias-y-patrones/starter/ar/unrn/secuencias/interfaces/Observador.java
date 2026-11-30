package ar.unrn.secuencias.interfaces;

/**
 * Define el Receptor en el patrón Observer.
 *
 * <h3>Contrato del Observador</h3>
 * <ul>
 *   <li><b>Reacción:</b> El observador debe procesar la información del sujeto
 *       mediante los métodos de consulta de {@link Observable}.</li>
 *   <li><b>No-Bloqueante:</b> Se recomienda que el procesamiento sea eficiente
 *       para no bloquear al sujeto durante las mutaciones.</li>
 *   <li><b>Restricción de Mutación:</b> No debe intentar modificar al sujeto
 *       mientras recibe la notificación, salvo que el sujeto lo permita
 *       explícitamente (riesgo de {@link IllegalStateException}).</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos observados.
 */
@FunctionalInterface
public interface Observador<T> {
    /**
     * Método invocado por el sujeto ante una mutación.
     *
     * @param observable Sujeto que disparó el evento.
     * @param indice     Posición del cambio.
     */
    void actualizar(Observable<T> observable, int indice);
}