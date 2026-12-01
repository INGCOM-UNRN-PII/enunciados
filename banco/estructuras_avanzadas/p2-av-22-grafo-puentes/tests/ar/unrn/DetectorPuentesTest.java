package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class DetectorPuentesTest {

    @Test
    @DisplayName("Detecta arista puente entre dos ciclos")
    void puenteEntreCiclos() {
        DetectorPuentes g = new DetectorPuentes(6);
        g.agregarArista(0, 1);
        g.agregarArista(1, 2);
        g.agregarArista(2, 0);
        g.agregarArista(2, 3);
        g.agregarArista(3, 4);
        g.agregarArista(4, 5);
        g.agregarArista(5, 3);

        List<int[]> puentes = g.encontrarPuentes();
        assertEquals(1, puentes.size());
        assertArrayEquals(new int[]{2, 3}, puentes.get(0));
    }

    @Test
    @DisplayName("En un árbol todas las aristas son puentes ordenados")
    void arbolTodasPuentes() {
        DetectorPuentes g = new DetectorPuentes(4);
        g.agregarArista(2, 3);
        g.agregarArista(0, 1);
        g.agregarArista(1, 2);
        List<int[]> puentes = g.encontrarPuentes();
        assertEquals(3, puentes.size());
        assertArrayEquals(new int[]{0, 1}, puentes.get(0));
        assertArrayEquals(new int[]{1, 2}, puentes.get(1));
        assertArrayEquals(new int[]{2, 3}, puentes.get(2));
    }

    @Test
    @DisplayName("Ciclo simple no tiene puentes")
    void cicloSinPuentes() {
        DetectorPuentes g = new DetectorPuentes(3);
        g.agregarArista(0, 1);
        g.agregarArista(1, 2);
        g.agregarArista(2, 0);
        assertTrue(g.encontrarPuentes().isEmpty());
    }

    @Test
    @DisplayName("Rechaza vértices inválidos y lazos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new DetectorPuentes(0));
        DetectorPuentes g = new DetectorPuentes(3);
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(1, 1));
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(0, 3));
    }
}
