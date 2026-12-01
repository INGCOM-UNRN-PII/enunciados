package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class RotacionMatrizTest {
    @Test
    @DisplayName("Rota matriz rectangular 90 grados horario y antihorario")
    void rotaRectangular() {
        int[][] m = {
            {1, 2, 3},
            {4, 5, 6}
        };
        int[][] horario = RotacionMatriz.rotar90Horario(m);
        assertArrayEquals(new int[][]{{4, 1}, {5, 2}, {6, 3}}, horario);

        int[][] anti = RotacionMatriz.rotar90Antihorario(m);
        assertArrayEquals(new int[][]{{3, 6}, {2, 5}, {1, 4}}, anti);
    }

    @Test
    @DisplayName("No muta la matriz original")
    void inmutabilidad() {
        int[][] m = {{1, 2}, {3, 4}};
        RotacionMatriz.rotar90Horario(m);
        assertArrayEquals(new int[][]{{1, 2}, {3, 4}}, m);
    }

    @Test
    @DisplayName("Cuatro rotaciones horarias devuelven la matriz original")
    void cuatroRotaciones() {
        int[][] m = {{1, 2}, {3, 4}};
        int[][] r = m;
        for (int i = 0; i < 4; i++) {
            r = RotacionMatriz.rotar90Horario(r);
        }
        assertArrayEquals(m, r);
    }

    @Test
    @DisplayName("Rechaza matrices nulas, vacías o irregulares")
    void invalidas() {
        assertThrows(IllegalArgumentException.class, () -> RotacionMatriz.rotar90Horario(null));
        assertThrows(IllegalArgumentException.class, () -> RotacionMatriz.rotar90Horario(new int[][]{}));
        assertThrows(IllegalArgumentException.class, () -> RotacionMatriz.rotar90Antihorario(new int[][]{{1, 2}, {3}}));
    }
}
