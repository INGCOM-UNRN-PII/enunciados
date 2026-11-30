package ar.unrn.secuencias.interfaces;

/**
 * Representa el estado interno de una secuencia, permitiendo alterar su comportamiento
 * según el modo de operación actual (Edición, Lectura, Bloqueado, etc.).
 *
 * @param <T> el tipo de los elementos en la secuencia.
 */
public interface EstadoSecuencia<T> {
    /**
     * Ejecuta la operación de modificación delegada por la secuencia.
     *
     * @param indice    el índice a modificar.
     * @param valor     el nuevo valor.
     * @param secuencia la secuencia que delega la operación.
     */
    void modificar(int indice, T valor, Indexable<T> secuencia);

    /**
     * Ejecuta la operación de obtención delegada por la secuencia.
     *
     * @param indice    el índice a obtener.
     * @param secuencia la secuencia que delega la operación.
     * @return el elemento obtenido.
     */
    T obtener(int indice, Indexable<T> secuencia);
}
