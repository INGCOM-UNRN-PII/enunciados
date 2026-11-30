package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ConversorMonedaTest {
    @Test
    @DisplayName("Convierte entre monedas registradas")
    void conversion() throws MonedaNoSoportadaException {
        ConversorMoneda c = new ConversorMoneda();
        c.registrarTasa("USD", 1000.0);
        c.registrarTasa("ARS", 1.0);
        assertEquals(2000.0, c.convertir(2.0, "usd", "ARS"), 1e-6);
    }

    @Test
    @DisplayName("Lanza MonedaNoSoportadaException si falta moneda")
    void monedaFaltante() {
        ConversorMoneda c = new ConversorMoneda();
        c.registrarTasa("ARS", 1.0);
        assertThrows(MonedaNoSoportadaException.class, () -> c.convertir(10, "EUR", "ARS"));
    }

    @Test
    @DisplayName("Lanza TasaInvalidaException ante tasa <= 0 o NaN")
    void tasaInvalida() {
        ConversorMoneda c = new ConversorMoneda();
        assertThrows(TasaInvalidaException.class, () -> c.registrarTasa("USD", 0));
        assertThrows(TasaInvalidaException.class, () -> c.registrarTasa("USD", Double.NaN));
    }

    @Test
    @DisplayName("Rechaza monto negativo")
    void montoNegativo() {
        ConversorMoneda c = new ConversorMoneda();
        c.registrarTasa("ARS", 1.0);
        assertThrows(IllegalArgumentException.class, () -> c.convertir(-5, "ARS", "ARS"));
    }
}
