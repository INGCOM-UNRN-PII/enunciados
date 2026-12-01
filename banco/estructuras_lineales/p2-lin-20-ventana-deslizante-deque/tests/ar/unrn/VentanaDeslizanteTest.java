package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class VentanaDeslizanteTest {

    @Test
    @DisplayName("Calcula máximos en ventana deslizante estándar")
    void ventanaEstandar() {
        int[] datos = {1, 3, -1, -3, 5, 3, 6, 7};
        assertArrayEquals(new int[]{3, 3, 5, 5, 6, 7}, VentanaDeslizante.maximosEnVentana(datos, 3));
    }

    @Test
    @DisplayName("Ventana de tamaño 1 y tamaño igual al arreglo")
    void ventanasExtremas() {
        int[] datos = {4, 2, 9, 1};
        assertArrayEquals(new int[]{4, 2, 9, 1}, VentanaDeslizante.maximosEnVentana(datos, 1));
        assertArrayEquals(new int[]{9}, VentanaDeslizante.maximosEnVentana(datos, 4));
    }

    @Test
    @DisplayName("Arreglo vacío devuelve arreglo vacío")
    void arregloVacio() {
        assertArrayEquals(new int[0], VentanaDeslizante.maximosEnVentana(new int[0], 3));
    }

    @Test
    @DisplayName("Parámetros inválidos lanzan IllegalArgumentException")
    void parametrosInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> VentanaDeslizante.maximosEnVentana(null, 2));
        assertThrows(IllegalArgumentException.class, () -> VentanaDeslizante.maximosEnVentana(new int[]{1, 2}, 0));
        assertThrows(IllegalArgumentException.class, () -> VentanaDeslizante.maximosEnVentana(new int[]{1, 2}, 3));
    }
}
