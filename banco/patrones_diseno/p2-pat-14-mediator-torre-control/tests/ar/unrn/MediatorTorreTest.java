package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class MediatorTorreTest {
    @Test
    @DisplayName("Impide aterrizaje simultáneo cuando la pista está ocupada")
    void pistaOcupada() {
        var torre = new TorreControlPistaUnica();
        var a1 = new Aeronave("LV-ABC", torre);
        var a2 = new Aeronave("LV-XYZ", torre);
        assertTrue(a1.pedirAterrizaje());
        assertTrue(a1.enTierra());
        assertFalse(a2.pedirAterrizaje());
        assertFalse(a2.enTierra());
    }

    @Test
    @DisplayName("Permite aterrizar a la segunda aeronave luego del despegue")
    void liberaPistaAlDespegar() {
        var torre = new TorreControlPistaUnica();
        var a1 = new Aeronave("LV-1", torre);
        var a2 = new Aeronave("LV-2", torre);
        assertTrue(a1.pedirAterrizaje());
        a1.despegar();
        assertTrue(a2.pedirAterrizaje());
        assertEquals(List.of("ATERRIZA:LV-1", "DESPEGA:LV-1", "ATERRIZA:LV-2"), torre.historial());
    }

    @Test
    @DisplayName("Despegar estando en vuelo lanza IllegalStateException")
    void despegarEnVueloFalla() {
        var torre = new TorreControlPistaUnica();
        var a1 = new Aeronave("LV-1", torre);
        assertThrows(IllegalStateException.class, a1::despegar);
    }

    @Test
    @DisplayName("Rechaza matrícula en blanco")
    void matriculaInvalida() {
        var torre = new TorreControlPistaUnica();
        assertThrows(IllegalArgumentException.class, () -> new Aeronave(" ", torre));
    }
}
