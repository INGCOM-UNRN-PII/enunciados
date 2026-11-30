package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class BuscadorBFSTest {

    @Test
    @DisplayName("Encuentra camino más corto y distancia mínima")
    void caminoMasCorto() {
        BuscadorBFS<String> grafo = new BuscadorBFS<>();
        grafo.agregarArista("A", "B");
        grafo.agregarArista("B", "C");
        grafo.agregarArista("C", "D");
        grafo.agregarArista("A", "E");
        grafo.agregarArista("E", "D");

        List<String> camino = grafo.caminoMasCorto("A", "D");
        assertEquals(List.of("A", "E", "D"), camino);
        assertEquals(2, grafo.distanciaMinima("A", "D"));
        assertEquals(0, grafo.distanciaMinima("A", "A"));
    }

    @Test
    @DisplayName("Retorna lista vacía y distancia -1 cuando no hay conexión")
    void sinConexion() {
        BuscadorBFS<Integer> grafo = new BuscadorBFS<>();
        grafo.agregarArista(1, 2);
        grafo.agregarVertice(3);

        assertTrue(grafo.caminoMasCorto(1, 3).isEmpty());
        assertEquals(-1, grafo.distanciaMinima(1, 3));
    }

    @Test
    @DisplayName("Recorrido BFS visita todos los vértices alcanzables por niveles")
    void recorridoBfs() {
        BuscadorBFS<Integer> grafo = new BuscadorBFS<>();
        grafo.agregarArista(1, 2);
        grafo.agregarArista(1, 3);
        grafo.agregarArista(2, 4);

        List<Integer> visitados = grafo.recorrerBFS(1);
        assertEquals(4, visitados.size());
        assertEquals(1, visitados.get(0));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException si algún vértice no existe")
    void verticesInexistentes() {
        BuscadorBFS<String> grafo = new BuscadorBFS<>();
        grafo.agregarVertice("A");
        assertThrows(IllegalArgumentException.class, () -> grafo.recorrerBFS("Z"));
        assertThrows(IllegalArgumentException.class, () -> grafo.caminoMasCorto("A", "Z"));
    }
}
