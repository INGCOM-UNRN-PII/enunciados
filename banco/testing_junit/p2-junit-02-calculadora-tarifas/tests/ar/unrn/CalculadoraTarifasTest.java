package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class CalculadoraTarifasTest {

    private CalculadoraTarifas calculadora;

    @BeforeEach
    void setUp() {
        calculadora = new CalculadoraTarifas();
    }

    @Test
    @DisplayName("Calcula desglose completo para envío estándar")
    void desgloseEstandar() {
        DesgloseTarifa d = calculadora.calcular(2.5, 100, ModalidadEnvio.ESTANDAR);
        assertAll(
            () -> assertEquals(1500.0, d.costoBase(), 0.01),
            () -> assertEquals(500.0, d.costoPeso(), 0.01),
            () -> assertEquals(1500.0, d.costoDistancia(), 0.01),
            () -> assertEquals(0.0, d.recargoExpress(), 0.01),
            () -> assertEquals(3500.0, d.total(), 0.01)
        );
    }

    @ParameterizedTest
    @CsvSource({
        "1.0, 10, ESTANDAR, 1850.0",
        "1.0, 10, EXPRESS, 2775.0",
        "50.0, 1, ESTANDAR, 11515.0"
    })
    @DisplayName("Calcula totales correctos según modalidad y valores límite")
    void calculaTotalesParametrizados(double peso, int km, ModalidadEnvio mod, double esperado) {
        assertEquals(esperado, calculadora.calcular(peso, km, mod).total(), 0.01);
    }

    @Test
    @DisplayName("Rechaza pesos, distancias y modalidades inválidas")
    void rechazaEntradasInvalidas() {
        assertAll(
            () -> assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(0, 10, ModalidadEnvio.ESTANDAR)),
            () -> assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(50.1, 10, ModalidadEnvio.ESTANDAR)),
            () -> assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(5, 0, ModalidadEnvio.ESTANDAR)),
            () -> assertThrows(IllegalArgumentException.class, () -> calculadora.calcular(5, 10, null))
        );
    }

    @Test
    @DisplayName("El envío express aplica exactamente 50% de recargo sobre el subtotal")
    void recargoExpressExacto() {
        DesgloseTarifa estandar = calculadora.calcular(4.0, 20, ModalidadEnvio.ESTANDAR);
        DesgloseTarifa express = calculadora.calcular(4.0, 20, ModalidadEnvio.EXPRESS);
        assertEquals(estandar.total() * 0.5, express.recargoExpress(), 0.01);
        assertEquals(estandar.total() * 1.5, express.total(), 0.01);
    }
}
