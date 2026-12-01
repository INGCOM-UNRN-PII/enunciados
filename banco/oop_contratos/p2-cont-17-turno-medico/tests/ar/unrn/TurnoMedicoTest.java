package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class TurnoMedicoTest {
    @Test
    @DisplayName("Reprogramar y marcar atendido cumplen transiciones válidas")
    void transicionesValidas() {
        LocalDateTime t1 = LocalDateTime.of(2026, 5, 10, 9, 0);
        TurnoMedico turno = new TurnoMedico("María", "Clínica", t1, 30);
        assertTrue(turno.estaActivo());
        turno.reprogramar(t1.plusHours(2));
        assertEquals(t1.plusHours(2), turno.inicio());
        turno.marcarAtendido();
        assertFalse(turno.estaActivo());
        assertEquals(EstadoTurno.ATENDIDO, turno.estado());
    }

    @Test
    @DisplayName("Turno cancelado no se superpone ni permite cambios")
    void cancelado() {
        LocalDateTime t1 = LocalDateTime.of(2026, 5, 10, 10, 0);
        TurnoMedico a = new TurnoMedico("Juan", "Trauma", t1, 30);
        TurnoMedico b = new TurnoMedico("Pedro", "Trauma", t1.plusMinutes(15), 30);
        assertTrue(a.seSuperponeCon(b));
        b.cancelar();
        assertFalse(a.seSuperponeCon(b));
        assertThrows(IllegalStateException.class, () -> b.reprogramar(t1.plusDays(1)));
    }

    @Test
    @DisplayName("Turnos adyacentes no se superponen")
    void adyacentes() {
        LocalDateTime t1 = LocalDateTime.of(2026, 5, 10, 10, 0);
        TurnoMedico a = new TurnoMedico("Juan", "Clínica", t1, 30);
        TurnoMedico b = new TurnoMedico("Ana", "Clínica", t1.plusMinutes(30), 30);
        assertFalse(a.seSuperponeCon(b));
    }

    @Test
    @DisplayName("Valida parámetros del constructor")
    void validaciones() {
        LocalDateTime ahora = LocalDateTime.of(2026, 5, 10, 10, 0);
        assertThrows(IllegalArgumentException.class, () -> new TurnoMedico(" ", "Clínica", ahora, 30));
        assertThrows(IllegalArgumentException.class, () -> new TurnoMedico("Ana", "Clínica", ahora, 0));
        assertThrows(IllegalArgumentException.class, () -> new TurnoMedico("Ana", "Clínica", null, 30));
    }
}
