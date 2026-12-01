package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class MatrizEspiralTest {
    @Test
    @DisplayName("Recorre matriz rectangular en espiral")
    void recorreRectangular() {
        int[][] m = {
            {1, 2, 3, 4},
            {5, 6, 7, 8},
            {9, 10, 11, 12}
        };
        assertArrayEquals(
            new int[]{1, 2, 3, 4, 8, 12, 11, 10, 9, 5, 6, 7},
            MatrizEspiral.recorrerEspiral(m)
        );
    }

    @Test
    @DisplayName("Genera matriz espiral 3x3 y 1x1")
    void generaEspiral() {
        assertArrayEquals(new int[][]{{1}}, MatrizEspiral.generarEspiral(1));
        assertArrayEquals(
            new int[][]{{1, 2, 3}, {8, 9, 4}, {7, 6, 5}},
            MatrizEspiral.generarEspiral(3)
        );
    }

    @Test
    @DisplayName("Recorrer la espiral generada produce 1..n*n")
    void idaYVuelta() {
        int[][] m = MatrizEspiral.generarEspiral(4);
        int[] rec = MatrizEspiral.recorrerEspiral(m);
        assertEquals(16, rec.length);
        for (int i = 0; i < 16; i++) {
            assertEquals(i + 1, rec[i]);
        }
    }

    @Test
    @DisplayName("Rechaza entradas inválidas")
    void invalidas() {
        assertThrows(IllegalArgumentException.class, () -> MatrizEspiral.generarEspiral(0));
        assertThrows(IllegalArgumentException.class, () -> MatrizEspiral.recorrerEspiral(null));
        assertThrows(IllegalArgumentException.class, () -> MatrizEspiral.recorrerEspiral(new int[][]{{1, 2}, {3}}));
    }
}
