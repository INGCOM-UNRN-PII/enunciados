package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraSeguraTest {
    @Test
    @DisplayName("Divide enteros correctamente")
    void divideNormal() throws DivisionPorCeroException {
        assertEquals(5, CalculadoraSegura.dividir(10, 2));
    }

    @Test
    @DisplayName("Divide arreglo completo")
    void divideTodos() throws DivisionPorCeroException {
        assertArrayEquals(new int[]{2, 4, 6}, CalculadoraSegura.dividirTodos(new int[]{4, 8, 12}, 2));
    }

    @Test
    @DisplayName("Lanza DivisionPorCeroException cuando el divisor es 0")
    void divisionPorCero() {
        assertThrows(DivisionPorCeroException.class, () -> CalculadoraSegura.dividir(10, 0));
        assertThrows(DivisionPorCeroException.class, () -> CalculadoraSegura.dividirTodos(new int[]{}, 0));
    }

    @Test
    @DisplayName("Rechaza arreglo nulo")
    void arregloNulo() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraSegura.dividirTodos(null, 2));
    }
}
