package ar.unrn.secuencias;

import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import ar.unrn.secuencias.interfaces.Expandable;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Suite de pruebas de regresión ("Sanity Check") para validar
 * el cumplimiento de los contratos de Indexable y Expandable.
 *
 * @param <T> Tipo de elemento para la secuencia de prueba.
 */
public abstract class ContratoExpandableTest<T> {

    protected Expandable<T> secuencia;

    /**
     * Factory method para obtener la implementación a testear.
     *
     * @return Una instancia vacía de la secuencia.
     */
    protected abstract Expandable<T> crearSecuencia();

    /**
     * Genera un elemento válido para las pruebas.
     *
     * @param semilla Un valor para diferenciar elementos.
     * @return Un objeto de tipo T.
     */
    protected abstract T crearElemento(int semilla);

    @BeforeEach
    void setUp() {
        this.secuencia = crearSecuencia();
    }

    @Test
    @DisplayName("Una secuencia nueva debe estar vacía")
    void testSecuenciaNuevaEstaVacia() {
        Assertions.assertEquals(0, secuencia.largo());
    }

    @Test
    @DisplayName("Agregar elementos debe incrementar el largo y mantener el orden")
    void testAgregarElementos() {
        T e1 = crearElemento(1);
        T e2 = crearElemento(2);

        secuencia.agregar(e1);
        Assertions.assertEquals(1, secuencia.largo());
        Assertions.assertEquals(e1, secuencia.obtener(0));

        secuencia.agregar(e2);
        Assertions.assertEquals(2, secuencia.largo());
        Assertions.assertEquals(e2, secuencia.obtener(1));
    }

    @Test
    @DisplayName("Modificar debe cambiar el valor en el índice sin alterar el largo")
    void testModificarElemento() {
        T e1 = crearElemento(1);
        T e2 = crearElemento(2);
        secuencia.agregar(e1);

        secuencia.modificar(0, e2);
        Assertions.assertEquals(1, secuencia.largo());
        Assertions.assertEquals(e2, secuencia.obtener(0));
    }

    @Test
    @DisplayName("Remover debe decrementar el largo y desplazar elementos")
    void testRemoverElemento() {
        T e1 = crearElemento(1);
        T e2 = crearElemento(2);
        T e3 = crearElemento(3);
        secuencia.agregar(e1);
        secuencia.agregar(e2);
        secuencia.agregar(e3);

        T removido = secuencia.remover(1); // remueve e2
        Assertions.assertEquals(e2, removido);
        Assertions.assertEquals(2, secuencia.largo());
        Assertions.assertEquals(e1, secuencia.obtener(0));
        Assertions.assertEquals(e3, secuencia.obtener(1));
    }

    @Test
    @DisplayName("Acceso fuera de rango debe lanzar IndiceFueraDeRangoException")
    void testIndicesFueraDeRango() {
        Assertions.assertThrows(IndiceFueraDeRangoException.class, () ->
                secuencia.obtener(0));
        Assertions.assertThrows(IndiceFueraDeRangoException.class, () ->
                secuencia.obtener(-1));

        secuencia.agregar(crearElemento(1));
        Assertions.assertThrows(IndiceFueraDeRangoException.class, () ->
                secuencia.obtener(1));

        Assertions.assertThrows(IndiceFueraDeRangoException.class, () ->
                secuencia.modificar(1, crearElemento(2)));

        Assertions.assertThrows(IndiceFueraDeRangoException.class, () ->
                secuencia.remover(1));
    }

    @Test
    @DisplayName("Agregar null debe lanzar ElementoNuloException si no está permitido")
    void testAgregarElementoNulo() {
        Assertions.assertThrows(ElementoNuloException.class, () ->
                secuencia.agregar(null));
    }
}
