package ar.unrn;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class AgendaTurnosTest {

    private LocalDateTime ahoraFijo;
    private AgendaTurnos agenda;

    @BeforeEach
    void setUp() {
        ahoraFijo = LocalDateTime.of(2026, 5, 10, 9, 0);
        Reloj relojStub = () -> ahoraFijo;
        agenda = new AgendaTurnos(relojStub);
    }

    @Test
    @DisplayName("Agenda turnos contiguos sin solapamiento y los devuelve ordenados")
    void agendaTurnosContiguosOrdenados() {
        Turno t2 = new Turno("Ana", LocalDateTime.of(2026, 5, 10, 10, 30), 30);
        Turno t1 = new Turno("Luis", LocalDateTime.of(2026, 5, 10, 10, 0), 30);
        agenda.agendar(t2);
        agenda.agendar(t1);

        assertIterableEquals(List.of(t1, t2), agenda.turnosDelDia(LocalDate.of(2026, 5, 10)));
    }

    @Test
    @DisplayName("Rechaza agendar un turno anterior al reloj actual")
    void rechazaTurnoEnElPasado() {
        Turno pasado = new Turno("Ana", ahoraFijo.minusMinutes(1), 30);
        assertThrows(IllegalStateException.class, () -> agenda.agendar(pasado));
    }

    @Test
    @DisplayName("Rechaza turnos que se solapan parcialmente")
    void rechazaSolapamiento() {
        agenda.agendar(new Turno("Ana", LocalDateTime.of(2026, 5, 10, 10, 0), 45));
        Turno solapado = new Turno("Beto", LocalDateTime.of(2026, 5, 10, 10, 30), 30);
        assertThrows(IllegalStateException.class, () -> agenda.agendar(solapado));
    }

    @Test
    @DisplayName("Permite agendar exactamente en la hora actual del reloj")
    void permiteAgendarEnHoraActual() {
        Turno exacto = new Turno("Clara", ahoraFijo, 20);
        assertDoesNotThrow(() -> agenda.agendar(exacto));
        assertEquals(1, agenda.turnosDelDia(ahoraFijo.toLocalDate()).size());
    }
}
