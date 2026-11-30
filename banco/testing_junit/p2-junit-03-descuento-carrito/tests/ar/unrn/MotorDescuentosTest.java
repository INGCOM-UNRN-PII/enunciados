package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

import static org.junit.jupiter.api.Assertions.*;

class MotorDescuentosTest {

    private MotorDescuentos motor;

    @BeforeEach
    void setUp() {
        motor = new MotorDescuentos();
    }

    @ParameterizedTest
    @CsvSource({
        "0.0, 0.0",
        "19999.99, 19999.99",
        "20000.0, 18000.0",
        "49999.99, 44999.99",
        "50000.0, 42500.0"
    })
    @DisplayName("Aplica escalas de descuento por volumen en los límites exactos")
    void escalasVolumenLimites(double subtotal, double esperado) {
        assertEquals(esperado, motor.calcularTotalConDescuento(subtotal, null), 0.001);
    }

    @Test
    @DisplayName("Aplica cupón acumulado sin superar el tope de $15000")
    void cuponConTope() {
        // 100000 * 0.85 = 85000 * 0.90 = 76500 -> descuento 23500 > 15000 -> topeado a 85000
        assertEquals(85000.0, motor.calcularTotalConDescuento(100000.0, "BIENVENIDA10"), 0.001);
        // 20000 * 0.90 = 18000 * 0.90 = 16200 -> descuento 3800 <= 15000
        assertEquals(16200.0, motor.calcularTotalConDescuento(20000.0, "BIENVENIDA10"), 0.001);
    }

    @Test
    @DisplayName("Rechaza subtotal negativo y cupón desconocido")
    void rechazaEntradasInvalidas() {
        assertThrows(IllegalArgumentException.class, () -> motor.calcularTotalConDescuento(-1.0, null));
        assertThrows(IllegalArgumentException.class, () -> motor.calcularTotalConDescuento(1000.0, "FAKE"));
    }

    @Test
    @DisplayName("Redondeo a 2 decimales sin pérdida de precisión")
    void redondeoDosDecimales() {
        assertEquals(9000.09, motor.calcularTotalConDescuento(10000.10, "BIENVENIDA10"), 0.001);
    }
}
