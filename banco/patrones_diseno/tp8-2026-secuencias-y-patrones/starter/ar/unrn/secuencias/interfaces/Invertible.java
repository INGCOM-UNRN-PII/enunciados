package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.excepciones.SecuenciaNoModificableException;


/**
 * Extiende {@link Indexable} para permitir la reversión del orden de los elementos.
 *
 * <h3>Contrato de Inversión</h3>
 * <ul>
 *   <li><b>In-Place:</b> La operación DEBE realizarse sobre la misma estructura,
 *       minimizando el uso de memoria adicional (preferentemente $O(1)$ extra).</li>
 *   <li><b>Integridad:</b> El {@link #largo()} DEBE permanecer inalterado tras
 *       la inversión.</li>
 *   <li><b>Simetría:</b> Dos inversiones consecutivas deben devolver la secuencia
 *       a su estado original.</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos.
 */
public interface Invertible<T> extends Indexable<T> {

    /**
     * Invierte el orden de los elementos.
     * <p>
     * El elemento en {@code i} pasa a estar en {@code largo() - 1 - i}.
     * </p>
     *
     * @throws SecuenciaNoModificableException si
     *                                         la secuencia es de solo lectura.
     * @contract.post {@code obtener(i) == old.obtener(largo() - 1 - i)}
     */
    void invertir();
}


