package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import java.util.Set;
import static org.junit.jupiter.api.Assertions.*;

class AnalizadorComponentesTest {

    @Test
    @DisplayName("Identifica múltiples componentes conexas y vértices aislados")
    void multiplesComponentes() {
        AnalizadorComponentes<String> g = new AnalizadorComponentes<>();
        g.agregarArista("A", "B");
        g.agregarArista("B", "C");
        g.agregarArista("D", "E");
        g.agregarVertice("F");

        assertEquals(3, g.contarComponentes());
        assertFalse(g.esConexo());
        List<Set<String>> comps = g.componentesConexas();
        assertTrue(comps.contains(Set.of("A", "B", "C")));
        assertTrue(comps.contains(Set.of("D", "E")));
        assertTrue(comps.contains(Set.of("F")));
    }

    @Test
    @DisplayName("Grafo conexo devuelve 1 componente y esConexo true")
    void grafoConexo() {
        AnalizadorComponentes<Integer> g = new AnalizadorComponentes<>();
        g.agregarArista(1, 2);
        g.agregarArista(2, 3);
        g.agregarArista(3, 1);

        assertTrue(g.esConexo());
        assertEquals(1, g.contarComponentes());
        assertEquals(3, g.recorrerDFS(1).size());
    }

    @Test
    @DisplayName("Grafo vacío tiene 0 componentes y no es conexo")
    void grafoVacio() {
        AnalizadorComponentes<Integer> g = new AnalizadorComponentes<>();
        assertEquals(0, g.contarComponentes());
        assertFalse(g.esConexo());
    }

    @Test
    @DisplayName("Lanza excepción si origen de DFS no existe o vértice es nulo")
    void validaciones() {
        AnalizadorComponentes<String> g = new AnalizadorComponentes<>();
        assertThrows(IllegalArgumentException.class, () -> g.agregarVertice(null));
        assertThrows(IllegalArgumentException.class, () -> g.recorrerDFS("X"));
    }
}
