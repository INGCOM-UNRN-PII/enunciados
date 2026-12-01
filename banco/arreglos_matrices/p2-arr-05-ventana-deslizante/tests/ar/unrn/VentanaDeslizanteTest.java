package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VentanaDeslizanteTest {
    @Test
    @DisplayName("Calcula máximos por ventana")
    void maximos() {
        int[] datos = {1, 3, -1, -3, 5, 3, 6, 7};
        assertArrayEquals(new int[]{3, 3, 5, 5, 6, 7}, VentanaDeslizante.maximoPorVentana(datos, 3));
    }

    @Test
    @DisplayName("Calcula suma máxima de ventana k")
    void sumaMaxima() {
        assertEquals(9, VentanaDeslizante.sumaMaximaVentana(new int[]{2, 1, 5, 1, 3, 2}, 3));
        assertEquals(-3, VentanaDeslizante.sumaMaximaVentana(new int[]{-5, -2, -1, -4}, 2));
    }

    @Test
    @DisplayName("Maneja k = 1 y k = datos.length")
    void extremosK() {
        int[] datos = {4, 2, 9};
        assertArrayEquals(new int[]{4, 2, 9}, VentanaDeslizante.maximoPorVentana(datos, 1));
        assertArrayEquals(new int[]{9}, VentanaDeslizante.maximoPorVentana(datos, 3));
        assertEquals(15, VentanaDeslizante.sumaMaximaVentana(datos, 3));
    }

    @Test
    @DisplayName("Rechaza datos nulos, vacíos o k fuera de rango")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> VentanaDeslizante.maximoPorVentana(null, 1));
        assertThrows(IllegalArgumentException.class, () -> VentanaDeslizante.maximoPorVentana(new int[]{1, 2}, 0));
        assertThrows(IllegalArgumentException.class, () -> VentanaDeslizante.sumaMaximaVentana(new int[]{1, 2}, 3));
    }
}
