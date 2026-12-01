package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GrafoSimpleTest {
    @Test
    @DisplayName("Agrega vértices, aristas bidireccionales y calcula grado")
    void aristasYGrado() {
        GrafoSimple<String> g = new GrafoSimple<>();
        assertTrue(g.agregarVertice("A"));
        assertFalse(g.agregarVertice("A"));
        g.agregarVertice("B");
        g.agregarVertice("C");
        g.agregarArista("A", "B");
        g.agregarArista("A", "C");

        assertTrue(g.existeArista("B", "A"));
        assertEquals(2, g.grado("A"));
        assertEquals(1, g.grado("B"));
    }

    @Test
    @DisplayName("Recorrido BFS visita por niveles")
    void bfs() {
        GrafoSimple<Integer> g = new GrafoSimple<>();
        for (int i = 1; i <= 5; i++) g.agregarVertice(i);
        g.agregarArista(1, 2);
        g.agregarArista(1, 3);
        g.agregarArista(2, 4);
        g.agregarArista(3, 5);
        assertEquals(List.of(1, 2, 3, 4, 5), g.recorridoBfs(1));
    }

    @Test
    @DisplayName("Eliminar arista actualiza ambos extremos")
    void eliminarArista() {
        GrafoSimple<String> g = new GrafoSimple<>();
        g.agregarVertice("X");
        g.agregarVertice("Y");
        g.agregarArista("X", "Y");
        assertTrue(g.eliminarArista("X", "Y"));
        assertFalse(g.existeArista("Y", "X"));
        assertFalse(g.eliminarArista("X", "Y"));
    }

    @Test
    @DisplayName("Rechaza lazos, nulos y vértices inexistentes")
    void validaciones() {
        GrafoSimple<String> g = new GrafoSimple<>();
        g.agregarVertice("A");
        assertThrows(IllegalArgumentException.class, () -> g.agregarVertice(null));
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista("A", "A"));
        assertThrows(IllegalStateException.class, () -> g.agregarArista("A", "Z"));
        assertThrows(IllegalStateException.class, () -> g.recorridoBfs("Z"));
    }
}
