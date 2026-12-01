package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CribaEratostenesTest {
    @Test
    @DisplayName("Calcula primos hasta 30")
    void primosHasta30() {
        assertArrayEquals(
            new int[]{2, 3, 5, 7, 11, 13, 17, 19, 23, 29},
            CribaEratostenes.primosHasta(30)
        );
        assertEquals(10, CribaEratostenes.cantidadPrimosHasta(30));
    }

    @Test
    @DisplayName("Maneja casos borde 0, 1 y 2")
    void casosBorde() {
        assertArrayEquals(new int[0], CribaEratostenes.primosHasta(0));
        assertArrayEquals(new int[0], CribaEratostenes.primosHasta(1));
        assertArrayEquals(new int[]{2}, CribaEratostenes.primosHasta(2));
        assertEquals(0, CribaEratostenes.cantidadPrimosHasta(1));
    }

    @Test
    @DisplayName("Cantidad de primos hasta 100 es 25")
    void primosHasta100() {
        assertEquals(25, CribaEratostenes.cantidadPrimosHasta(100));
    }

    @Test
    @DisplayName("Rechaza n negativo")
    void negativo() {
        assertThrows(IllegalArgumentException.class, () -> CribaEratostenes.primosHasta(-1));
        assertThrows(IllegalArgumentException.class, () -> CribaEratostenes.cantidadPrimosHasta(-10));
    }
}
