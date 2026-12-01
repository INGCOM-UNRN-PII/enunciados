package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TarifaElectricaTest {
    @Test
    @DisplayName("Consumo cero cobra solo cargo fijo")
    void consumoCero() {
        TarifaElectrica tarifa = new TarifaElectrica(1000, 50, 200, 100);
        assertEquals(1000, tarifa.calcularCostoCentavos(0));
    }

    @Test
    @DisplayName("Consumo dentro del umbral cobra tarifa base")
    void consumoDentroUmbral() {
        TarifaElectrica tarifa = new TarifaElectrica(1000, 50, 200, 100);
        assertEquals(11000, tarifa.calcularCostoCentavos(200));
    }

    @Test
    @DisplayName("Consumo excedido aplica tarifa diferencial solo al excedente")
    void consumoConExcedente() {
        TarifaElectrica tarifa = new TarifaElectrica(1000, 50, 200, 100);
        assertEquals(16000, tarifa.calcularCostoCentavos(250));
    }

    @Test
    @DisplayName("Rechaza invariantes rotas y consumo negativo")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new TarifaElectrica(-1, 50, 200, 100));
        assertThrows(IllegalArgumentException.class, () -> new TarifaElectrica(1000, 80, 200, 50));
        TarifaElectrica tarifa = new TarifaElectrica(1000, 50, 200, 100);
        assertThrows(IllegalArgumentException.class, () -> tarifa.calcularCostoCentavos(-1));
    }
}
