package ar.unrn.secuencias.interfaces;

/**
 * Estrategia de validación de elementos (Patrón Strategy).
 *
 * <h3>Contratos de Validación</h3>
 * <ul>
 *   <li><b>Inmutabilidad:</b> El método {@code esValido} NO debe modificar el objeto
 *       recibido ni el estado interno del validador (pureza).</li>
 *   <li><b>Idempotencia:</b> Múltiples llamadas con el mismo elemento deben
 *       retornar el mismo resultado.</li>
 *   <li><b>Silencio:</b> No debe lanzar excepciones ante una invalidez de negocio;
 *       debe retornar {@code false}.</li>
 * </ul>
 *
 * @param <T> Tipo del elemento a evaluar.
 */
@FunctionalInterface
public interface Validador<T> {

    /**
     * Determina si el elemento cumple con la regla de negocio.
     *
     * @param aValidar Elemento a testear.
     * @return {@code true} si es válido, {@code false} en caso contrario.
     */
    boolean esValido(T aValidar);
}
