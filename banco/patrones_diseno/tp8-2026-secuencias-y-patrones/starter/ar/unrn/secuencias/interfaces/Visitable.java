package ar.unrn.secuencias.interfaces;

/**
 * Elemento receptor en el patrón Visitor.
 *
 * <h3>Contrato de Doble Despacho</h3>
 * <ul>
 *   <li><b>Aceptación:</b> El método {@link #visitar(Visitor)} DEBE invocar el
 *       método {@code visita} del visitante, pasando la referencia adecuada.</li>
 *   <li><b>Travesía:</b> Si el receptor es una estructura, es responsable de
 *       dirigir al visitante a través de todos sus elementos contenidos.</li>
 * </ul>
 *
 * @param <T> Tipo de los elementos procesables.
 */
@FunctionalInterface
public interface Visitable<T> {
    /**
     * Acepta un visitante para ejecutar una operación externa.
     *
     * @param visitor Instancia del algoritmo a aplicar.
     */
    void visitar(Visitor<T, ?> visitor);
}