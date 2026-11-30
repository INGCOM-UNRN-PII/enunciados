package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ValidadorDelimitadoresTest {
    private final ValidadorDelimitadores validador = new ValidadorDelimitadores();

    @Test
    @DisplayName("Acepta expresiones válidas con delimitadores anidados y texto")
    void expresionesValidas() {
        assertTrue(validador.estaBalanceado(""));
        assertTrue(validador.estaBalanceado("([{}])"));
        assertTrue(validador.estaBalanceado("if (a[0] == {1 + (2 * 3)}) { return; }"));
    }

    @Test
    @DisplayName("Rechaza cierres sin apertura previa")
    void cierreSinApertura() {
        assertFalse(validador.estaBalanceado(")"));
        assertFalse(validador.estaBalanceado("a + b]"));
    }

    @Test
    @DisplayName("Rechaza delimitadores cruzados o sin cerrar")
    void delimitadoresCruzadosOSinCerrar() {
        assertFalse(validador.estaBalanceado("([)]"));
        assertFalse(validador.estaBalanceado("((a + b)"));
        assertFalse(validador.estaBalanceado("{[}"));
    }

    @Test
    @DisplayName("Lanza IllegalArgumentException si la entrada es nula")
    void entradaNula() {
        assertThrows(IllegalArgumentException.class, () -> validador.estaBalanceado(null));
    }
}
