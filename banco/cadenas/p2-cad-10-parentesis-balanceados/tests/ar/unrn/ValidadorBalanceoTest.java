package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorBalanceoTest {
    @Test
    @DisplayName("Acepta expresiones correctamente balanceadas")
    void balanceadas() {
        assertTrue(ValidadorBalanceo.estaBalanceado("{a + [b * (c - d)]}"));
        assertTrue(ValidadorBalanceo.estaBalanceado(""));
    }

    @Test
    @DisplayName("Rechaza cierres cruzados")
    void cierresCruzados() {
        assertFalse(ValidadorBalanceo.estaBalanceado("([)]"));
    }

    @Test
    @DisplayName("Rechaza aperturas o cierres sobrantes")
    void sobrantes() {
        assertFalse(ValidadorBalanceo.estaBalanceado("((a)"));
        assertFalse(ValidadorBalanceo.estaBalanceado("a))"));
    }

    @Test
    @DisplayName("Rechaza expresión nula")
    void nula() {
        assertFalse(ValidadorBalanceo.estaBalanceado(null));
    }
}
