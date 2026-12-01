package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class NumerosArmstrongTest {
    @Test
    @DisplayName("Detecta números Armstrong de 1, 3 y 4 dígitos")
    void detectaArmstrong() {
        assertTrue(NumerosArmstrong.esArmstrong(0));
        assertTrue(NumerosArmstrong.esArmstrong(153));
        assertTrue(NumerosArmstrong.esArmstrong(370));
        assertTrue(NumerosArmstrong.esArmstrong(9474));
        assertFalse(NumerosArmstrong.esArmstrong(154));
    }

    @Test
    @DisplayName("Cuenta números Armstrong en un rango")
    void cuentaEnRango() {
        assertEquals(10, NumerosArmstrong.contarEnRango(0, 9));
        assertEquals(4, NumerosArmstrong.contarEnRango(100, 500));
    }

    @Test
    @DisplayName("Rechaza números negativos")
    void negativos() {
        assertThrows(IllegalArgumentException.class, () -> NumerosArmstrong.esArmstrong(-1));
        assertThrows(IllegalArgumentException.class, () -> NumerosArmstrong.contarEnRango(-5, 10));
    }

    @Test
    @DisplayName("Rechaza rango invertido")
    void rangoInvertido() {
        assertThrows(IllegalArgumentException.class, () -> NumerosArmstrong.contarEnRango(200, 100));
    }
}
