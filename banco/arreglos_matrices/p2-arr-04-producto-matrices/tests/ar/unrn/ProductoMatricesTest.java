package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ProductoMatricesTest {
    @Test
    @DisplayName("Multiplica matrices rectangulares compatibles")
    void multiplicaRectangulares() {
        int[][] a = {{1, 2, 3}, {4, 5, 6}};
        int[][] b = {{7, 8}, {9, 10}, {11, 12}};
        assertArrayEquals(
            new int[][]{{58, 64}, {139, 154}},
            ProductoMatrices.multiplicar(a, b)
        );
    }

    @Test
    @DisplayName("Multiplicar por identidad conserva la matriz")
    void porIdentidad() {
        int[][] a = {{3, -1}, {2, 5}};
        int[][] id = {{1, 0}, {0, 1}};
        assertArrayEquals(a, ProductoMatrices.multiplicar(a, id));
    }

    @Test
    @DisplayName("Rechaza dimensiones incompatibles")
    void incompatibles() {
        int[][] a = {{1, 2}};
        int[][] b = {{1, 2}};
        assertThrows(IllegalArgumentException.class, () -> ProductoMatrices.multiplicar(a, b));
    }

    @Test
    @DisplayName("Rechaza matrices nulas o irregulares")
    void invalidas() {
        assertThrows(IllegalArgumentException.class, () -> ProductoMatrices.multiplicar(null, new int[][]{{1}}));
        assertThrows(IllegalArgumentException.class, () -> ProductoMatrices.multiplicar(new int[][]{{1}, {1, 2}}, new int[][]{{1}}));
    }
}
