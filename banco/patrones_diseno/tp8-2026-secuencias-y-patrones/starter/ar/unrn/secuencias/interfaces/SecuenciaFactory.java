package ar.unrn.secuencias.interfaces;

/**
 * Define una interfaz para la creación de secuencias especializadas.
 *
 * @param <T> el tipo de los elementos en las secuencias creadas.
 */
public interface SecuenciaFactory<T> {
    /**
     * Crea una secuencia con protecciones de seguridad.
     *
     * @return una instancia de Indexable configurada.
     */
    Indexable<T> crearSecuenciaSegura();

    /**
     * Crea una secuencia configurada para estar ordenada.
     *
     * @return una instancia de Indexable configurada.
     */
    Indexable<T> crearSecuenciaOrdenada();

    /**
     * Crea una secuencia con soporte para persistencia.
     *
     * @return una instancia de Indexable configurada.
     */
    Indexable<T> crearSecuenciaPersistente();
}
