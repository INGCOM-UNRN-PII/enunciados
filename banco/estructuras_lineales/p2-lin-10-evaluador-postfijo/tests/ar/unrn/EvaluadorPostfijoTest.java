package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class EvaluadorPostfijoTest {
    private final EvaluadorPostfijo eval = new EvaluadorPostfijo();

    @Test
    @DisplayName("Evalúa expresiones compuestas respetando orden de operandos")
    void expresionesValidas() {
        assertEquals(14, eval.evaluar("3 4 + 2 *"));
        assertEquals(5, eval.evaluar("15 7 1 1 + - / 3 * 2 1 1 + + -"));
        assertEquals(-3, eval.evaluar("2 5 -"));
    }

    @Test
    @DisplayName("Evalúa un único número")
    void unSoloNumero() {
        assertEquals(42, eval.evaluar("  42  "));
    }

    @Test
    @DisplayName("Rechaza división por cero")
    void divisionPorCero() {
        assertThrows(IllegalArgumentException.class, () -> eval.evaluar("10 0 /"));
    }

    @Test
    @DisplayName("Rechaza expresiones inválidas o vacías")
    void expresionesInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> eval.evaluar(null));
        assertThrows(IllegalArgumentException.class, () -> eval.evaluar("   "));
        assertThrows(IllegalArgumentException.class, () -> eval.evaluar("3 +"));
        assertThrows(IllegalArgumentException.class, () -> eval.evaluar("3 4 5 +"));
        assertThrows(IllegalArgumentException.class, () -> eval.evaluar("3 x +"));
    }
}
