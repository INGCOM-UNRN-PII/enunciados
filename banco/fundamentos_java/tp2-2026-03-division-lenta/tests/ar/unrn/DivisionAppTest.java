package ar.unrn;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

/**
 * Probamos diferentes casos para verificar el cálculo de la división y el resto.
 */
@DisplayName("Ejercicio 1 - Tests para División")
@SuppressWarnings("PMD.TooManyMethods")
class DivisionAppTest {

    @Test
    @DisplayName("División exacta positiva")
    void testDivisionExactaPositiva() {
        long dividendo = 10;
        long divisor = 2;
        long cocienteEsperado = 5;
        long restoEsperado = 0;

        long cociente = DivisionApp.division(dividendo, divisor);
        long resto = DivisionApp.resto(dividendo, divisor);

        Assertions.assertEquals(cocienteEsperado, cociente, "El cociente debiera ser 5");
        Assertions.assertEquals(restoEsperado, resto, "El resto debiera ser 0");
    }

    @Test
    @DisplayName("División no exacta positiva")
    void testDivisionNoExactaPositiva() {
        long dividendo = 10;
        long divisor = 3;
        long cocienteEsperado = 3;
        long restoEsperado = 1;

        long cociente = DivisionApp.division(dividendo, divisor);
        long resto = DivisionApp.resto(dividendo, divisor);

        Assertions.assertEquals(cocienteEsperado, cociente, "El cociente debiera ser 3");
        Assertions.assertEquals(restoEsperado, resto, "El resto debiera ser 1");
    }

    @Test
    @DisplayName("División exacta negativa")
    void testDivisionExactaNegativa() {
        long dividendo = -10;
        long divisor = 2;
        long cocienteEsperado = -5;
        long restoEsperado = 0;

        long cociente = DivisionApp.division(dividendo, divisor);
        long resto = DivisionApp.resto(dividendo, divisor);

        Assertions.assertEquals(cocienteEsperado, cociente, "El cociente debiera ser -5");
        Assertions.assertEquals(restoEsperado, resto, "El resto debiera ser 0");
    }

    @Test
    @DisplayName("División no exacta negativa")
    void testDivisionNoExactaNegativa() {
        long dividendo = -10;
        long divisor = 3;
        long cocienteEsperado = -3;
        long restoEsperado = -1;

        long cociente = DivisionApp.division(dividendo, divisor);
        long resto = DivisionApp.resto(dividendo, divisor);

        Assertions.assertEquals(cocienteEsperado, cociente, "El cociente debiera ser -3");
        Assertions.assertEquals(restoEsperado, resto, "El resto debiera ser -1");
    }

    @Test
    @DisplayName("División por uno")
    void testDivisionPorUno() {
        long dividendo = 10;
        long divisor = 1;
        long cocienteEsperado = 10;
        long restoEsperado = 0;

        long cociente = DivisionApp.division(dividendo, divisor);
        long resto = DivisionApp.resto(dividendo, divisor);

        Assertions.assertEquals(cocienteEsperado, cociente, "El cociente debiera ser 10");
        Assertions.assertEquals(restoEsperado, resto, "El resto debiera ser 0");
    }

    @Test
    @DisplayName("División por cero")
    void testDivisionPorCero() {
        long dividendo = 10;
        long divisor = 0;

        Assertions.assertThrows(ArithmeticException.class, () -> {
            DivisionApp.division(dividendo, divisor);
        }, "No se puede dividir por cero");
    }
}