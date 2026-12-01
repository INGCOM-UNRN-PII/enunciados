package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class KadaneTest {
    @Test
    @DisplayName("Encuentra suma máxima y rango en arreglo mixto")
    void arregloMixto() {
        int[] datos = {-2, 1, -3, 4, -1, 2, 1, -5, 4};
        assertEquals(6, Kadane.sumaMaximaSubarreglo(datos));
        assertArrayEquals(new int[]{3, 6, 6}, Kadane.rangoSumaMaxima(datos));
    }

    @Test
    @DisplayName("Funciona cuando todos los elementos son negativos")
    void todosNegativos() {
        int[] datos = {-8, -3, -6, -2, -5};
        assertEquals(-2, Kadane.sumaMaximaSubarreglo(datos));
        assertArrayEquals(new int[]{3, 3, -2}, Kadane.rangoSumaMaxima(datos));
    }

    @Test
    @DisplayName("Maneja arreglo de un solo elemento")
    void unElemento() {
        assertArrayEquals(new int[]{0, 0, 7}, Kadane.rangoSumaMaxima(new int[]{7}));
    }

    @Test
    @DisplayName("Rechaza arreglo nulo o vacío")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> Kadane.sumaMaximaSubarreglo(null));
        assertThrows(IllegalArgumentException.class, () -> Kadane.rangoSumaMaxima(new int[0]));
    }
}
