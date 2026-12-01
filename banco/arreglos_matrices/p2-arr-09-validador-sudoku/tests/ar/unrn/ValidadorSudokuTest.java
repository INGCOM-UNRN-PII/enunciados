package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorSudokuTest {
    private int[][] tableroParcialValido() {
        return new int[][]{
            {5, 3, 0, 0, 7, 0, 0, 0, 0},
            {6, 0, 0, 1, 9, 5, 0, 0, 0},
            {0, 9, 8, 0, 0, 0, 0, 6, 0},
            {8, 0, 0, 0, 6, 0, 0, 0, 3},
            {4, 0, 0, 8, 0, 3, 0, 0, 1},
            {7, 0, 0, 0, 2, 0, 0, 0, 6},
            {0, 6, 0, 0, 0, 0, 2, 8, 0},
            {0, 0, 0, 4, 1, 9, 0, 0, 5},
            {0, 0, 0, 0, 8, 0, 0, 7, 9}
        };
    }

    @Test
    @DisplayName("Acepta tablero parcial válido")
    void tableroValido() {
        assertTrue(ValidadorSudoku.esTableroValido(tableroParcialValido()));
    }

    @Test
    @DisplayName("Detecta duplicado en fila, columna o caja")
    void detectaDuplicados() {
        int[][] t = tableroParcialValido();
        t[0][2] = 5;
        assertFalse(ValidadorSudoku.esFilaValida(t, 0));
        assertFalse(ValidadorSudoku.esTableroValido(t));

        int[][] t2 = tableroParcialValido();
        t2[1][1] = 3;
        assertFalse(ValidadorSudoku.esSubcuadriculaValida(t2, 0, 0));
    }

    @Test
    @DisplayName("Rechaza valores fuera de 0..9")
    void valorFueraDeRango() {
        int[][] t = tableroParcialValido();
        t[4][4] = 10;
        assertFalse(ValidadorSudoku.esTableroValido(t));
    }

    @Test
    @DisplayName("Lanza excepción ante dimensiones o índices inválidos")
    void dimensionesInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> ValidadorSudoku.esTableroValido(new int[8][9]));
        assertThrows(IllegalArgumentException.class, () -> ValidadorSudoku.esSubcuadriculaValida(tableroParcialValido(), 1, 0));
    }
}
