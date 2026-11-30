package ar.unrn.secuencias.interfaces;

/**
 * Estrategia de ordenamiento encapsulada (Patrón Strategy).
 *
 * <h3>Contrato del Algoritmo</h3>
 * <ul>
 *   <li><b>Desacoplamiento:</b> El ordenador DEBE interactuar con el arreglo
 *       exclusivamente a través de los métodos de {@link Indexable}
 *       ({@code obtener}, {@code modificar}, {@code largo}).</li>
 * </ul>
 *
 * @param <T> Tipo comparable.
 */
@FunctionalInterface
public interface Ordenador<T extends Comparable<T>> {
    /**
     * Ejecuta el algoritmo sobre la secuencia provista.
     *
     * @param arreglo Estructura de datos a reorganizar.
     */
    void ordenar(Indexable<T> arreglo);
}
