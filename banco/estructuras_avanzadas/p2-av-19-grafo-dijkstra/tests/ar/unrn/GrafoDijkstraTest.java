package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GrafoDijkstraTest {

    @Test
    @DisplayName("Calcula distancias mínimas y reconstruye camino óptimo")
    void caminoYDistancias() {
        GrafoDijkstra g = new GrafoDijkstra(5);
        g.agregarArista(0, 1, 10);
        g.agregarArista(0, 2, 3);
        g.agregarArista(2, 1, 1);
        g.agregarArista(1, 3, 2);
        g.agregarArista(2, 3, 8);
        g.agregarArista(3, 4, 4);

        assertArrayEquals(new int[]{0, 4, 3, 6, 10}, g.distanciasDesde(0));
        assertEquals(List.of(0, 2, 1, 3, 4), g.caminoMinimo(0, 4));
    }

    @Test
    @DisplayName("Vértice inalcanzable tiene distancia MAX_VALUE y camino vacío")
    void verticeInalcanzable() {
        GrafoDijkstra g = new GrafoDijkstra(3);
        g.agregarArista(0, 1, 5);
        int[] dist = g.distanciasDesde(0);
        assertEquals(Integer.MAX_VALUE, dist[2]);
        assertEquals(List.of(), g.caminoMinimo(0, 2));
    }

    @Test
    @DisplayName("Camino de un vértice a sí mismo es lista de un elemento")
    void caminoMismoVertice() {
        GrafoDijkstra g = new GrafoDijkstra(2);
        assertEquals(List.of(1), g.caminoMinimo(1, 1));
    }

    @Test
    @DisplayName("Rechaza vértices inválidos y pesos negativos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new GrafoDijkstra(0));
        GrafoDijkstra g = new GrafoDijkstra(3);
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(0, 1, -1));
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(0, 3, 2));
    }
}
