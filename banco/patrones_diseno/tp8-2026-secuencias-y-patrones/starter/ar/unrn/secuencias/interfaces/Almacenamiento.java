package ar.unrn.secuencias.interfaces;

/**
 * Define el contrato para el almacenamiento físico de los datos en el patrón Bridge.
 *
 * @param <T> el tipo de los elementos almacenados.
 */
public interface Almacenamiento<T> {
    /**
     * Guarda un valor en la posición especificada.
     *
     * @param indice la posición de almacenamiento.
     * @param valor  el valor a guardar.
     */
    void guardar(int indice, T valor);

    /**
     * Recupera un valor de la posición especificada.
     *
     * @param indice la posición de almacenamiento.
     * @return el valor recuperado.
     */
    T recuperar(int indice);

    /**
     * Retorna la capacidad total del almacenamiento.
     *
     * @return el número de elementos que puede contener.
     */
    int capacidad();
}
