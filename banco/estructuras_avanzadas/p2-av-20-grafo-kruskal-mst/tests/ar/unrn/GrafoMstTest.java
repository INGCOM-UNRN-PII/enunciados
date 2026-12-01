package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class GrafoMstTest {

    @Test
    @DisplayName("Calcula el costo mínimo del MST con Kruskal")
    void mstValido() {
        GrafoMst g = new GrafoMst(4);
        g.agregarArista(0, 1, 10);
        g.agregarArista(0, 2, 6);
        g.agregarArista(0, 3, 5);
        g.agregarArista(1, 3, 15);
        g.agregarArista(2, 3, 4);
        assertEquals(19, g.costoMst());
        assertEquals(3, g.cantidadAristasMst());
    }

    @Test
    @DisplayName("Grafo de un vértice tiene MST de costo 0 y 0 aristas")
    void unVertice() {
        GrafoMst g = new GrafoMst(1);
        assertEquals(0, g.costoMst());
        assertEquals(0, g.cantidadAristasMst());
    }

    @Test
    @DisplayName("Grafo disconexo lanza IllegalStateException")
    void grafoDisconexo() {
        GrafoMst g = new GrafoMst(4);
        g.agregarArista(0, 1, 3);
        g.agregarArista(2, 3, 5);
        assertThrows(IllegalStateException.class, g::costoMst);
    }

    @Test
    @DisplayName("Valida vértices y tamaño del grafo")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new GrafoMst(0));
        GrafoMst g = new GrafoMst(3);
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(-1, 2, 1));
    }
}
