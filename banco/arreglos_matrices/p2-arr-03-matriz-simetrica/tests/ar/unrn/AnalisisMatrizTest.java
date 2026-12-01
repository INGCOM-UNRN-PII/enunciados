package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class AnalisisMatrizTest {
    @Test
    @DisplayName("Detecta matrices simétricas y no simétricas")
    void simetria() {
        assertTrue(AnalisisMatriz.esSimetrica(new int[][]{{1, 7, 3}, {7, 4, -5}, {3, -5, 6}}));
        assertFalse(AnalisisMatriz.esSimetrica(new int[][]{{1, 2}, {3, 4}}));
    }

    @Test
    @DisplayName("Detecta matriz identidad")
    void identidad() {
        assertTrue(AnalisisMatriz.esIdentidad(new int[][]{{1, 0, 0}, {0, 1, 0}, {0, 0, 1}}));
        assertFalse(AnalisisMatriz.esIdentidad(new int[][]{{1, 0}, {0, 2}}));
    }

    @Test
    @DisplayName("Calcula la traza")
    void traza() {
        assertEquals(11, AnalisisMatriz.traza(new int[][]{{1, 2}, {3, 10}}));
    }

    @Test
    @DisplayName("Rechaza matrices no cuadradas, nulas o vacías")
    void invalidas() {
        assertThrows(IllegalArgumentException.class, () -> AnalisisMatriz.esSimetrica(new int[][]{{1, 2, 3}, {4, 5, 6}}));
        assertThrows(IllegalArgumentException.class, () -> AnalisisMatriz.esIdentidad(null));
        assertThrows(IllegalArgumentException.class, () -> AnalisisMatriz.traza(new int[][]{}));
    }
}
