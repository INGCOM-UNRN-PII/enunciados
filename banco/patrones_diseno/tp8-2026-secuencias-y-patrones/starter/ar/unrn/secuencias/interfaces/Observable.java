package ar.unrn.secuencias.interfaces;

/**
 * Define el Sujeto en el patrón Observer.
 *
 * <h3>Contrato de Notificación</h3>
 * <ul>
 *   <li><b>Obligatoriedad:</b> DEBE notificar ante cualquier cambio en el
 *       contenido o estructura (INSERT, UPDATE, DELETE).</li>
 *   <li><b>Consistencia Previa:</b> El estado del sujeto DEBE ser consistente
 *       antes de invocar {@code notificarObservadores}.</li>
 *   <li><b>Evitación de Ciclos:</b> Se recomienda detectar notificaciones
 *       reentrantes (si un observador intenta mutar al sujeto durante la
 *       notificación).</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos observados.
 */
public interface Observable<T> extends Indexable<T> {
    /**
     * Registra un nuevo observador.
     *
     * @param observador Instancia no-nula a suscribir.
     */
    void addObserver(Observador<T> observador);

    /**
     * Elimina un observador registrado.
     *
     * @param observador Instancia a desvincular.
     */
    void removeObserver(Observador<T> observador);

    /**
     * Informa a todos los suscriptores sobre un cambio.
     *
     * @param indice Posición afectada por la mutación.
     */
    void notificarObservadores(int indice);
}