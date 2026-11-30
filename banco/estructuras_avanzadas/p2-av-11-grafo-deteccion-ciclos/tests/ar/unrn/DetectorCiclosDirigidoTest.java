package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class DetectorCiclosDirigidoTest {

    @Test
    @DisplayName("DAG con diamante no tiene ciclos (distingue cruce de back-edge)")
    void dagDiamanteSinCiclo() {
        DetectorCiclosDirigido<String> g = new DetectorCiclosDirigido<>();
        g.agregarArista("A", "B");
        g.agregarArista("A", "C");
        g.agregarArista("B", "D");
        g.agregarArista("C", "D");

        assertFalse(g.tieneCiclo());
    }

    @Test
    @DisplayName("Detecta ciclo directo e indirecto")
    void detectaCiclo() {
        DetectorCiclosDirigido<Integer> g = new DetectorCiclosDirigido<>();
        g.agregarArista(1, 2);
        g.agregarArista(2, 3);
        g.agregarArista(3, 1);

        assertTrue(g.tieneCiclo());
    }

    @Test
    @DisplayName("Detecta lazo sobre el mismo vértice")
    void detectaLazo() {
        DetectorCiclosDirigido<String> g = new DetectorCiclosDirigido<>();
        g.agregarArista("A", "A");
        assertTrue(g.tieneCiclo());
    }

    @Test
    @DisplayName("Grafo vacío o sin aristas no tiene ciclos y valida nulos")
    void vacioYNulos() {
        DetectorCiclosDirigido<String> g = new DetectorCiclosDirigido<>();
        assertFalse(g.tieneCiclo());
        g.agregarVertice("X");
        assertFalse(g.tieneCiclo());
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(null, "X"));
    }
}
