package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class EnviosTest {

    @Test
    @DisplayName("Calcula costos y días para envío local, nacional e internacional")
    void costosYDias() {
        Envio local = new EnvioLocal(2.0);
        Envio nacional = new EnvioNacional(2.0, 1000);
        Envio intl = new EnvioInternacional(2.0, 1500.0);

        assertAll(
            () -> assertEquals(1200.0, local.calcularCosto(), 0.01),
            () -> assertEquals(1, local.diasEstimados()),
            () -> assertEquals(7300.0, nacional.calcularCosto(), 0.01),
            () -> assertEquals(3, nacional.diasEstimados()),
            () -> assertEquals(8100.0, intl.calcularCosto(), 0.01),
            () -> assertEquals(7, intl.diasEstimados())
        );
    }

    @Test
    @DisplayName("Rechaza peso no positivo en la superclase")
    void rechazaPesoInvalido() {
        assertThrows(IllegalArgumentException.class, () -> new EnvioLocal(0));
    }

    @Test
    @DisplayName("Rechaza distancia inválida y arancel negativo")
    void rechazaParametrosSubclases() {
        assertThrows(IllegalArgumentException.class, () -> new EnvioNacional(1.0, 0));
        assertThrows(IllegalArgumentException.class, () -> new EnvioInternacional(1.0, -10));
    }

    @Test
    @DisplayName("Envío nacional corto estima 1 día")
    void nacionalCorto() {
        assertEquals(1, new EnvioNacional(1.0, 499).diasEstimados());
    }
}
