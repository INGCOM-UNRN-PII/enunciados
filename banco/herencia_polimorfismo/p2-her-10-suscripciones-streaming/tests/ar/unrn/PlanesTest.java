package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class PlanesTest {

    @Test
    @DisplayName("PlanBasico y PlanEstandar tienen valores esperados")
    void basicoYEstandar() {
        PlanSuscripcion b = new PlanBasico();
        PlanSuscripcion e = new PlanEstandar();
        assertAll(
            () -> assertEquals(3000.0, b.precioMensual()),
            () -> assertEquals(1, b.pantallasSimultaneas()),
            () -> assertFalse(b.incluye4K()),
            () -> assertEquals(5500.0, e.precioMensual()),
            () -> assertEquals(2, e.pantallasSimultaneas()),
            () -> assertFalse(e.incluye4K())
        );
    }

    @Test
    @DisplayName("PlanFamiliar suma precio y pantallas por perfiles extra")
    void familiarConExtras() {
        PlanSuscripcion f = new PlanFamiliar(2);
        assertEquals(10000.0, f.precioMensual());
        assertEquals(6, f.pantallasSimultaneas());
        assertTrue(f.incluye4K());
    }

    @Test
    @DisplayName("Rechaza perfiles extra fuera de [0, 3]")
    void rechazaPerfilesInvalidos() {
        assertThrows(IllegalArgumentException.class, () -> new PlanFamiliar(-1));
        assertThrows(IllegalArgumentException.class, () -> new PlanFamiliar(4));
    }

    @Test
    @DisplayName("Permite calcular facturación polimórfica de una lista de planes")
    void facturacionPolimorfica() {
        List<PlanSuscripcion> planes = List.of(new PlanBasico(), new PlanEstandar(), new PlanFamiliar(0));
        double total = planes.stream().mapToDouble(PlanSuscripcion::precioMensual).sum();
        assertEquals(16500.0, total, 0.01);
    }
}
