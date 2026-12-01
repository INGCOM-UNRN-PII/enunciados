package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDate;
import static org.junit.jupiter.api.Assertions.*;

class HistorialConductorTest {
    @Test
    @DisplayName("Acumula multas y puntos de distintas infracciones")
    void acumulaInfracciones() {
        LocalDate hoy = LocalDate.of(2026, 4, 1);
        HistorialConductor h = new HistorialConductor("Carlos");
        h.registrarInfraccion(new ExcesoVelocidad("AA111BB", hoy, 20)); // 30000, 4 pts
        h.registrarInfraccion(new EstacionamientoProhibido("AA111BB", hoy)); // 12000, 2 pts
        assertEquals(42000, h.totalMultasCentavos());
        assertEquals(6, h.totalPuntosDescontados());
        assertFalse(h.licenciaSuspendida());
    }

    @Test
    @DisplayName("Suspende licencia al alcanzar 20 puntos")
    void suspendeLicencia() {
        LocalDate hoy = LocalDate.of(2026, 4, 1);
        HistorialConductor h = new HistorialConductor("Carlos");
        h.registrarInfraccion(new SemaforoRojo("AA111BB", hoy)); // 10
        h.registrarInfraccion(new SemaforoRojo("AA111BB", hoy)); // 10
        assertEquals(20, h.totalPuntosDescontados());
        assertTrue(h.licenciaSuspendida());
    }

    @Test
    @DisplayName("Exceso mayor a 30 km/h descuenta 8 puntos")
    void excesoGrave() {
        Infraccion inf = new ExcesoVelocidad("AB123CD", LocalDate.now(), 35);
        assertEquals(8, inf.puntosDescontados());
        assertEquals(52500, inf.calcularMultaCentavos());
    }

    @Test
    @DisplayName("Valida argumentos inválidos")
    void validaciones() {
        assertThrows(IllegalArgumentException.class, () -> new HistorialConductor(" "));
        assertThrows(IllegalArgumentException.class, () -> new ExcesoVelocidad("AA111BB", LocalDate.now(), 0));
        assertThrows(IllegalArgumentException.class, () -> new HistorialConductor("Ana").registrarInfraccion(null));
    }
}
