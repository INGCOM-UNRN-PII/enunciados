package ar.unrn.secuencias;

import ar.unrn.EjemploUsoApp;
import ar.unrn.secuencias.excepciones.ElementoNuloException;
import ar.unrn.secuencias.excepciones.IndiceFueraDeRangoException;
import ar.unrn.secuencias.interfaces.Expandable;
import org.junit.jupiter.api.DisplayName;

import java.util.ArrayList;
import java.util.List;

/**
 * Ejemplo de cómo un se debe implementar el Sanity Check para su implementación.
 * <p>
 * En un escenario real, el estudiante reemplazaría 'MockExpandable' por su 'ArregloDinamico'.
 * </p>
 */
@DisplayName("Sanity Check: Implementación de Referencia (Mock)")
class MockExpandableTest extends ContratoExpandableTest<Integer> {

    @Override
    protected Expandable<Integer> crearSecuencia() {
        return new EjemploUsoApp.MockExpandable<Integer>();
    }

    @Override
    protected Integer crearElemento(int semilla) {
        return semilla * 10;
    }
}
