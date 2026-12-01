package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VerificadorBipartitoTest {

    @Test
    @DisplayName("Ciclo par es bipartito")
    void cicloPar() {
        VerificadorBipartito g = new VerificadorBipartito(4);
        g.agregarArista(0, 1);
        g.agregarArista(1, 2);
        g.agregarArista(2, 3);
        g.agregarArista(3, 0);
        assertTrue(g.esBipartito());
    }

    @Test
    @DisplayName("Ciclo impar en una segunda componente hace al grafo no bipartito")
    void componenteConCicloImpar() {
        VerificadorBipartito g = new VerificadorBipartito(5);
        g.agregarArista(0, 1);
        g.agregarArista(2, 3);
        g.agregarArista(3, 4);
        g.agregarArista(4, 2);
        assertFalse(g.esBipartito());
    }

    @Test
    @DisplayName("Grafo sin aristas es bipartito")
    void sinAristas() {
        VerificadorBipartito g = new VerificadorBipartito(3);
        assertTrue(g.esBipartito());
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException con vértices inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new VerificadorBipartito(0));
        VerificadorBipartito g = new VerificadorBipartito(2);
        assertThrows(IllegalArgumentException.class, () -> g.agregarArista(0, 2));
    }
}
