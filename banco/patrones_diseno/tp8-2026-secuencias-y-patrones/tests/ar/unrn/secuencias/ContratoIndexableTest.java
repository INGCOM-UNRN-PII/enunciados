package ar.unrn.secuencias;

import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import ar.unrn.secuencias.interfaces.Indexable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Suite de pruebas base para validar el contrato de Indexable.
 * <p>
 * Esta clase es abstracta y debe ser extendida para probar implementaciones
 * concretas de Indexable (tanto fijas como dinámicas).
 * </p>
 *
 * @param <T> Tipo de elemento para la secuencia de prueba.
 */

public abstract class ContratoIndexableTest<T> {

    /**
     * Factory method para obtener la implementación a testear ya poblada.
     *
     * @param elementos Elementos iniciales de la secuencia.
     *
     * @return Una instancia de Indexable con los elementos provistos.
     */
    protected abstract Indexable<T> crearSecuencia(T[] elementos);

    /**
     * Genera un elemento válido para las pruebas.
     *
     * @param semilla Un valor para diferenciar elementos.
     *
     * @return Un objeto de tipo T.
     */
    protected abstract T crearElemento(int semilla);

    @Test
    @DisplayName("Largo debe coincidir con la cantidad de elementos iniciales")
    @SuppressWarnings("unsafe")
    void testLargo() {
        T e1 = crearElemento(1);
        T e2 = crearElemento(2);
        T[] arr = (T[]) new Object[]{e1, e2}; // Cast inseguro pero controlado en el test
        Indexable<T> seq = crearSecuencia(arr);

        Assertions.assertEquals(2, seq.largo());
    }

    @Test
    @DisplayName("Obtener debe retornar el elemento correcto en el índice")
    @SuppressWarnings("unsafe")
    void testObtener() {
        T e1 = crearElemento(1);
        T[] arr = (T[]) new Object[]{e1};
        Indexable<T> seq = crearSecuencia(arr);

        Assertions.assertEquals(e1, seq.obtener(0));
    }

    @Test
    @DisplayName("Modificar debe actualizar el valor sin cambiar el largo")
    @SuppressWarnings("unsafe")
    void testModificar() {
        T e1 = crearElemento(1);
        T e2 = crearElemento(2);
        T[] arr = (T[]) new Object[]{e1};
        Indexable<T> seq = crearSecuencia(arr);

        seq.modificar(0, e2);
        Assertions.assertEquals(e2, seq.obtener(0));
        Assertions.assertEquals(1, seq.largo());
    }

    @Test
    @DisplayName("Acceso con índice negativo debe lanzar IndiceFueraDeRangoException")
    @SuppressWarnings("unsafe")
    void testIndiceNegativo() {
        T[] arr = (T[]) new Object[]{crearElemento(1)};
        Indexable<T> seq = crearSecuencia(arr);

        Assertions.assertThrows(IndiceFueraDeRangoException.class, () -> seq.obtener(-1));
        Assertions.assertThrows(IndiceFueraDeRangoException.class, () -> seq.modificar(-1, crearElemento(2)));
    }

    @Test
    @DisplayName("Acceso con índice igual al largo debe lanzar IndiceFueraDeRangoException")
    @SuppressWarnings("unsafe")
    void testIndiceLimiteSuperior() {
        T[] arr = (T[]) new Object[]{crearElemento(1)};
        Indexable<T> seq = crearSecuencia(arr);

        Assertions.assertThrows(IndiceFueraDeRangoException.class, () -> seq.obtener(1));
        Assertions.assertThrows(IndiceFueraDeRangoException.class, () -> seq.modificar(1, crearElemento(2)));
    }
}
