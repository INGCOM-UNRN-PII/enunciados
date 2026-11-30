package ar.unrn.secuencias.interfaces;

import ar.unrn.secuencias.excepciones.ComparadorNuloException;
import ar.unrn.secuencias.excepciones.ElementoNuloException;

import java.util.Comparator;

/**
 * Extiende {@link Indexable} para permitir la reorganización de elementos.
 * Requiere que {@code T} sea {@link Comparable}.
 *
 * <h3>Contratos de Ordenamiento</h3>
 * <ul>
 *   <li><b>Estabilidad:</b> Se recomienda que los algoritmos sean estables (preserven
 *       el orden relativo de elementos iguales).</li>
 *   <li><b>Consistencia:</b> Tras el ordenamiento, todos los elementos originales
 *       deben estar presentes (permutación).</li>
 *   <li><b>Integridad:</b> El {@link #largo()} DEBE permanecer inalterado.</li>
 * </ul>
 *
 * @param <T> Tipo comparable.
 */
public interface Ordenable<T extends Comparable<T>> extends Indexable<T> {

    /**
     * Ordena según el orden natural de {@code T}.
     *
     * @throws ElementoNuloException si existen
     *                               nulos y el tipo {@code T} no puede compararlos.
     */
    void ordenar();

    /**
     * Ordena utilizando un criterio externo.
     *
     * @param comparador Criterio de comparación.
     *
     * @throws ComparadorNuloException si
     *                                 {@code comparador == null}.
     */
    void ordenar(java.util.Comparator<? super T> comparador);
}