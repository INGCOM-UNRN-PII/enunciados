package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class GrafoNoDirigidoTest {

    @Test
    @DisplayName("Agrega vértices y aristas bidireccionales sin duplicados")
    void agregarVerticesYAristas() {
        GrafoNoDirigido<String> g = new GrafoNoDirigido<>();
        assertTrue(g.agregarArista("A", "B"));
        assertFalse(g.agregarArista("B", "A"));
        assertTrue(g.agregarArista("A", "C"));

        assertEquals(3, g.cantidadVertices());
        assertEquals(2, g.cantidadAristas());
        assertTrue(g.sonAdyacentes("A", "B"));
        assertTrue(g.sonAdyacentes("B", "A"));
        assertEquals(Set.of("B", "C"), g.vecinos("A"));
        assertEquals(2, g.grado("A"));
    }

    @Test
    @DisplayName("Elimina aristas actualizando grados y conteo")
    void eliminarArista() {
        GrafoNoDirigido<Integer> g = new GrafoNoDirigido<>();
        g.agregarArista(1, 2);
        g.agregarArista(2, 3);

        assertTrue(g.eliminarArista(1, 2));
        assertFalse(g.eliminarArista(1, 2));
        assertFalse(g.sonAdyacentes(1, 2));
        assertEquals(1, g.cantidadAristas());
        assertEquals(0, g.grado(1));
    }

    @Test
    @DisplayName("Rechaza lazos y vértices nulos o inexistentes")
    void validaciones() {
        GrafoNoDirigido<String> g = new GrafoNoDirigido<>();
        assertThrows(IllegalArgumentException.class, () -> g.agregarVertice(null));
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista("A", "A"));
        assertThrows(IllegalArgumentException.class, () -> g.vecinos("Z"));
        assertThrows(IllegalArgumentException.class, () -> g.grado("Z"));
    }

    @Test
    @DisplayName("Vértice aislado tiene grado 0")
    void verticeAislado() {
        GrafoNoDirigido<String> g = new GrafoNoDirigido<>();
        assertTrue(g.agregarVertice("X"));
        assertFalse(g.agregarVertice("X"));
        assertEquals(0, g.grado("X"));
        assertTrue(g.vecinos("X").isEmpty());
    }
}
