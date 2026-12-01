package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class BusquedaBinariaTest {
    @Test
    @DisplayName("Encuentra elementos presentes y retorna -1 si faltan")
    void busquedaBasica() {
        int[] datos = {2, 5, 8, 12, 16, 23};
        assertEquals(3, BusquedaBinaria.buscar(datos, 12));
        assertEquals(-1, BusquedaBinaria.buscar(datos, 10));
    }

    @Test
    @DisplayName("Encuentra el primer índice cuando hay duplicados")
    void primerIndiceDuplicados() {
        int[] datos = {1, 2, 2, 2, 3, 4};
        assertEquals(1, BusquedaBinaria.primerIndice(datos, 2));
        assertEquals(-1, BusquedaBinaria.primerIndice(datos, 5));
    }

    @Test
    @DisplayName("Maneja arreglo vacío")
    void arregloVacio() {
        assertEquals(-1, BusquedaBinaria.buscar(new int[0], 1));
        assertEquals(-1, BusquedaBinaria.primerIndice(new int[0], 1));
    }

    @Test
    @DisplayName("Rechaza arreglo nulo o desordenado")
    void invalidos() {
        assertThrows(IllegalArgumentException.class, () -> BusquedaBinaria.buscar(null, 1));
        assertThrows(IllegalArgumentException.class, () -> BusquedaBinaria.primerIndice(new int[]{1, 3, 2}, 2));
    }
}
