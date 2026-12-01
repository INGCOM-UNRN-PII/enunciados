package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class FenwickTreeTest {

    @Test
    @DisplayName("Construye desde arreglo y consulta prefijos y rangos")
    void consultasIniciales() {
        FenwickTree ft = new FenwickTree(new int[]{2, 1, 1, 3, 2, 3, 4, 5});
        assertEquals(12, ft.sumaPrefijo(5));
        assertEquals(12, ft.sumaRango(3, 6));
        assertEquals(2, ft.sumaRango(0, 0));
    }

    @Test
    @DisplayName("Actualiza valores y recalcula sumas en O(log n)")
    void actualizacionPuntual() {
        FenwickTree ft = new FenwickTree(5);
        ft.sumarEn(1, 10);
        ft.sumarEn(3, 7);
        ft.sumarEn(1, -4);
        assertEquals(6, ft.sumaPrefijo(2));
        assertEquals(13, ft.sumaRango(0, 4));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException en constructores inválidos")
    void constructoresInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new FenwickTree(0));
        assertThrows(IllegalArgumentException.class, () -> new FenwickTree((int[]) null));
        assertThrows(IllegalArgumentException.class, () -> new FenwickTree(new int[0]));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException ante índices o rangos inválidos")
    void rangosInvalidos() {
        FenwickTree ft = new FenwickTree(4);
        assertThrows(IllegalArgumentException.class, () -> ft.sumarEn(-1, 5));
        assertThrows(IllegalArgumentException.class, () -> ft.sumaPrefijo(4));
        assertThrows(IllegalArgumentException.class, () -> ft.sumaRango(2, 1));
    }
}
