package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CalculadoraArgsTest {
    @Test
    @DisplayName("Evalúa las cuatro operaciones básicas")
    void operacionesBasicas() {
        assertEquals(15, CalculadoraArgs.evaluar(new String[]{"10", "+", "5"}));
        assertEquals(5, CalculadoraArgs.evaluar(new String[]{"10", "-", "5"}));
        assertEquals(50, CalculadoraArgs.evaluar(new String[]{"10", "*", "5"}));
        assertEquals(2, CalculadoraArgs.evaluar(new String[]{"10", "/", "4"}));
    }

    @Test
    @DisplayName("Rechaza cantidad incorrecta de argumentos")
    void cantidadIncorrecta() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraArgs.evaluar(null));
        assertThrows(IllegalArgumentException.class, () -> CalculadoraArgs.evaluar(new String[]{"1", "+"}));
    }

    @Test
    @DisplayName("Rechaza división por cero")
    void divisionPorCero() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraArgs.evaluar(new String[]{"8", "/", "0"}));
    }

    @Test
    @DisplayName("Rechaza operador o número inválido")
    void operadorONumeroInvalido() {
        assertThrows(IllegalArgumentException.class, () -> CalculadoraArgs.evaluar(new String[]{"x", "+", "2"}));
        assertThrows(IllegalArgumentException.class, () -> CalculadoraArgs.evaluar(new String[]{"2", "%", "2"}));
    }
}
