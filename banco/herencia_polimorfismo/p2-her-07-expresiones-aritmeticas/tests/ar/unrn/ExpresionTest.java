package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class ExpresionTest {

    @Test
    @DisplayName("Evalúa expresión compuesta (3 + 5) * (10 - 2)")
    void evaluaCompuesta() {
        Expresion expr = new Multiplicacion(
            new Suma(new Literal(3), new Literal(5)),
            new Resta(new Literal(10), new Literal(2))
        );
        assertEquals(64.0, expr.evaluar(), 0.001);
        assertEquals("((3.0 + 5.0) * (10.0 - 2.0))", expr.infija());
    }

    @Test
    @DisplayName("Evalúa división válida")
    void divisionValida() {
        Expresion div = new Division(new Literal(15), new Literal(3));
        assertEquals(5.0, div.evaluar(), 0.001);
    }

    @Test
    @DisplayName("Lanza ArithmeticException al dividir por cero")
    void divisionPorCero() {
        Expresion div = new Division(new Literal(10), new Resta(new Literal(5), new Literal(5)));
        assertThrows(ArithmeticException.class, div::evaluar);
    }

    @Test
    @DisplayName("Rechaza operandos nulos")
    void rechazaNulos() {
        assertThrows(NullPointerException.class, () -> new Suma(null, new Literal(1)));
    }
}
