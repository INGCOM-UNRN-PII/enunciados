package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TrianguloPascalTest {
    @Test
    @DisplayName("Calcula coeficientes binomiales")
    void coeficientes() {
        assertEquals(1L, TrianguloPascal.coeficienteBinomial(0, 0));
        assertEquals(10L, TrianguloPascal.coeficienteBinomial(5, 2));
        assertEquals(184756L, TrianguloPascal.coeficienteBinomial(20, 10));
    }

    @Test
    @DisplayName("Genera filas del triángulo de Pascal")
    void filas() {
        assertArrayEquals(new long[]{1}, TrianguloPascal.fila(0));
        assertArrayEquals(new long[]{1, 4, 6, 4, 1}, TrianguloPascal.fila(4));
    }

    @Test
    @DisplayName("Rechaza parámetros negativos o k > n")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> TrianguloPascal.coeficienteBinomial(-1, 0));
        assertThrows(IllegalArgumentException.class, () -> TrianguloPascal.coeficienteBinomial(4, 5));
        assertThrows(IllegalArgumentException.class, () -> TrianguloPascal.fila(-2));
    }

    @Test
    @DisplayName("Verifica simetría de la fila")
    void simetria() {
        long[] f = TrianguloPascal.fila(7);
        assertEquals(f[2], f[5]);
        assertEquals(1L, f[0]);
        assertEquals(1L, f[7]);
    }
}
