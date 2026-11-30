package ar.unrn;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


/**
 * Probamos combinaciones de signos y tamaños de números incluyendo el cero.
 */
@DisplayName("Ejercicio 1 - Tests para Suma Lenta")
@SuppressWarnings("PMD.TooManyMethods")
class SumaAppTest {

    @Test
    @DisplayName("Números positivos chicos iguales")
    void testPositivosIguales() {
        int esperado = 10;
        int primero = 5;
        int segundo = 5;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser positivo y chico");
    }

    @Test
    @DisplayName("Números positivos chicos con chicos")
    void testPositivosChicos() {
        int esperado = 3;
        int primero = 1;
        int segundo = 2;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser positivo y chico");
    }

    @Test
    @DisplayName("Números positivos grande con grande")
    void testPositivosGrandes() {
        int esperado = 1_111_111_110;
        int primero = 123_456_789;
        int segundo = 987_654_321;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser grande");
    }

    @Test
    @DisplayName("Números positivos grande con chico")
    void testPositivosGrandeChico() {
        int esperado = 1_234_567_891;
        int primero = 1_234_567_890;
        int segundo = 1;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser positivo");
    }

    @Test
    @DisplayName("Números positivos con cero")
    void testNumeroCero() {
        int esperado = 1_234;
        int primero = 1_234;
        int segundo = 0;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                " debiera ser el mismo");
    }

    @Test
    @DisplayName("Cero con número positivos")
    void testCeroNumero() {
        int esperado = 1_234;
        int primero = 0;
        int segundo = 1_234;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser el mismo");
    }

    @Test
    @DisplayName("Cero con cero")
    void testCeroCero() {
        int esperado = 0;
        int primero = 0;
        int segundo = 0;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser cero");
    }

    @Test
    @DisplayName("Números negativos iguales")
    void testNegativosIguales() {
        int esperado = -10;
        int primero = -5;
        int segundo = -5;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser negativo y chico");
    }

    @Test
    @DisplayName("Números negativos chicos")
    void testNegativosChicos() {
        int esperado = -3;
        int primero = -1;
        int segundo = -2;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser negativo");
    }

    @Test
    @DisplayName("Números negativos grandes")
    void testNegativosGrandes() {
        int esperado = -1_111_111_110;
        int primero = -123_456_789;
        int segundo = -987_654_321;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser negativo y grande");
    }

    @Test
    @DisplayName("Número positivo con negativo")
    void testPositivoNegativo() {
        int esperado = 11;
        int primero = 12;
        int segundo = -1;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser positivo");
    }

    @Test
    @DisplayName("Número negativo con positivo")
    void testNegativoPositivo() {
        int esperado = -11;
        int primero = -12;
        int segundo = 1;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser negativo");
    }

    @Test
    @DisplayName("Números negativos iguales")
    void testACero() {
        int esperado = 0;
        int primero = 1_234;
        int segundo = -1_234;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser cero");
    }

    @Test
    @DisplayName("Número negativo con positivo")
    void testPositivoNegativoGrande() {
        int esperado = -246_913_569;
        int primero = -1_234_567_890;
        int segundo = 987_654_321;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser negativo");
    }

    @Test
    @DisplayName("Números positivos iguales")
    void testNegativoPositivoGrande() {
        int esperado = 864_197_532;
        int primero = 987_654_321;
        int segundo = -123_456_789;
        int resultado = SumaApp.suma(primero, segundo);
        Assertions.assertEquals(esperado, resultado,
                "debiera ser positivo");
    }


}
