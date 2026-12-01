package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class PoliticasReembolsoTest {
    @Test
    @DisplayName("Todas las políticas cumplen postcondición LSP")
    void todasCumplenContrato() {
        var proc = new ProcesadorDevoluciones();
        assertEquals(500.0, proc.procesar(new ReembolsoTotal(), 500.0), 0.001);
        assertEquals(250.0, proc.procesar(new ReembolsoPorcentual(0.5), 500.0), 0.001);
        assertEquals(300.0, proc.procesar(new ReembolsoConTope(300.0), 500.0), 0.001);
        assertEquals(100.0, proc.procesar(new ReembolsoConTope(300.0), 100.0), 0.001);
    }

    @Test
    @DisplayName("Detecta implementación que viola LSP devolviendo más que el original")
    void detectaViolacionLsp() {
        var proc = new ProcesadorDevoluciones();
        PoliticaReembolso tramposa = m -> m + 50;
        assertThrows(IllegalStateException.class, () -> proc.procesar(tramposa, 100.0));
    }

    @Test
    @DisplayName("Valida porcentaje fuera de [0, 1]")
    void validaPorcentaje() {
        assertThrows(IllegalArgumentException.class, () -> new ReembolsoPorcentual(1.2));
        assertThrows(IllegalArgumentException.class, () -> new ReembolsoPorcentual(-0.1));
    }

    @Test
    @DisplayName("Rechaza monto original negativo")
    void rechazaMontoNegativo() {
        var proc = new ProcesadorDevoluciones();
        assertThrows(IllegalArgumentException.class, () -> proc.procesar(new ReembolsoTotal(), -10.0));
    }
}
