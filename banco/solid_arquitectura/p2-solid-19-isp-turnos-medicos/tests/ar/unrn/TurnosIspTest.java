package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class TurnosIspTest {
    @Test
    @DisplayName("Agenda, consulta y cancela turnos usando interfaces segregadas")
    void flujoCompleto() {
        var agenda = new AgendaMedicaMemoria();
        var recepcion = new ModuloRecepcion(agenda, agenda);
        var portal = new PortalSoloLectura(agenda);

        Turno t1 = recepcion.registrar("Ana", "Clínica", "2026-12-01T10:00");
        assertEquals(1, portal.contarTurnosPaciente("Ana"));
        assertTrue(agenda.buscarPorId(t1.id()).isPresent());
        assertTrue(recepcion.anular(t1.id()));
        assertEquals(0, portal.contarTurnosPaciente("Ana"));
    }

    @Test
    @DisplayName("Impide doble reserva en misma especialidad y horario")
    void impideSuperposicion() {
        var agenda = new AgendaMedicaMemoria();
        agenda.agendar("Ana", "Clínica", "2026-12-01T10:00");
        assertThrows(IllegalStateException.class, () -> agenda.agendar("Luis", "Clínica", "2026-12-01T10:00"));
    }

    @Test
    @DisplayName("Cancelar ID inexistente devuelve false")
    void cancelarInexistente() {
        var agenda = new AgendaMedicaMemoria();
        assertFalse(agenda.cancelar("TURNO-999"));
    }

    @Test
    @DisplayName("Rechaza datos en blanco al agendar")
    void rechazaDatosBlancos() {
        var agenda = new AgendaMedicaMemoria();
        assertThrows(IllegalArgumentException.class, () -> agenda.agendar("", "Clínica", "10:00"));
    }
}
