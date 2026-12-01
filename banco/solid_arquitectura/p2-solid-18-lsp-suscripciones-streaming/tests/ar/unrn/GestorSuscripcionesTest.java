package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class GestorSuscripcionesTest {
    @Test
    @DisplayName("Calcula suma anual polimórficamente respetando LSP")
    void sumaCostoAnual() {
        var gestor = new GestorSuscripciones();
        List<PlanSuscripcion> planes = List.of(new PlanBasico(100), new PlanFamiliar(200, 4));
        assertEquals(1200 + 2040, gestor.sumarCostoAnual(planes), 0.001);
    }

    @Test
    @DisplayName("Filtra planes compatibles con pantallas requeridas")
    void filtraCompatibles() {
        var gestor = new GestorSuscripciones();
        var basico = new PlanBasico(100);
        var familiar = new PlanFamiliar(200, 4);
        var compatibles = gestor.filtrarCompatibles(List.of(basico, familiar), 3);
        assertEquals(List.of(familiar), compatibles);
    }

    @Test
    @DisplayName("Rechaza PlanFamiliar con menos de 2 pantallas")
    void validaPlanFamiliar() {
        assertThrows(IllegalArgumentException.class, () -> new PlanFamiliar(150, 1));
    }

    @Test
    @DisplayName("Rechaza pantallas activas <= 0 en reproducción simultánea")
    void rechazaPantallasNoPositivas() {
        var basico = new PlanBasico(100);
        assertFalse(basico.permiteReproduccionSimultanea(0));
        assertTrue(basico.permiteReproduccionSimultanea(1));
    }
}
