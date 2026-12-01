package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class ContratoLaboralTest {
    @Test
    @DisplayName("Relación de dependencia paga presentismo solo con >= 160 horas")
    void relacionDependencia() {
        ContratoLaboral c = new ContratoRelacionDependencia("Ana", "L1", 100_000, 15_000);
        assertEquals(115_000, c.calcularPagoMensualCentavos(160, 0));
        assertEquals(100_000, c.calcularPagoMensualCentavos(159, 0));
    }

    @Test
    @DisplayName("Contrato por hora paga extras al 150%")
    void porHoraConExtras() {
        ContratoLaboral c = new ContratoPorHora("Luis", "L2", 1000);
        assertEquals(160_000 + 15_000, c.calcularPagoMensualCentavos(170, 0));
    }

    @Test
    @DisplayName("Contrato por comisión suma base y porcentaje de ventas")
    void comision() {
        ContratoLaboral c = new ContratoComision("Eva", "L3", 50_000, 10);
        assertEquals(70_000, c.calcularPagoMensualCentavos(100, 200_000));
    }

    @Test
    @DisplayName("Rechaza parámetros inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new ContratoPorHora(" ", "L1", 100));
        ContratoLaboral c = new ContratoPorHora("Ana", "L1", 100);
        assertThrows(IllegalArgumentException.class, () -> c.calcularPagoMensualCentavos(-1, 0));
    }
}
