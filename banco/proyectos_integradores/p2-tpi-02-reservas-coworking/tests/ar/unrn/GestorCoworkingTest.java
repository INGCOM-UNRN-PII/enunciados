package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.time.LocalDateTime;
import static org.junit.jupiter.api.Assertions.*;

class GestorCoworkingTest {

    @Test
    @DisplayName("Reserva calcula monto y permite reservas contiguas sin solapamiento")
    void reservasContiguas() {
        GestorCoworking g = new GestorCoworking();
        g.registrarSala(new Sala("S1", 6, 2000.0));
        LocalDateTime t1 = LocalDateTime.of(2026, 7, 10, 9, 0);
        LocalDateTime t2 = LocalDateTime.of(2026, 7, 10, 11, 0);
        LocalDateTime t3 = LocalDateTime.of(2026, 7, 10, 13, 0);

        Reserva r1 = g.reservar("R1", "S1", "Ana", t1, t2);
        Reserva r2 = g.reservar("R2", "S1", "Luis", t2, t3);
        assertEquals(4000.0, r1.montoTotal());
        assertEquals(2, g.reservasDeSala("S1").size());
        assertEquals("R1", g.reservasDeSala("S1").get(0).id());
    }

    @Test
    @DisplayName("Detecta solapamiento y lanza SolapamientoException")
    void solapamiento() {
        GestorCoworking g = new GestorCoworking();
        g.registrarSala(new Sala("S1", 4, 1500.0));
        g.reservar("R1", "S1", "Ana", LocalDateTime.of(2026, 7, 10, 10, 0), LocalDateTime.of(2026, 7, 10, 12, 0));
        assertThrows(SolapamientoException.class, () ->
                g.reservar("R2", "S1", "Juan", LocalDateTime.of(2026, 7, 10, 11, 0), LocalDateTime.of(2026, 7, 10, 13, 0)));
    }

    @Test
    @DisplayName("Política de reembolso según anticipación de 24 horas")
    void cancelacionYReembolso() {
        GestorCoworking g = new GestorCoworking();
        g.registrarSala(new Sala("S1", 4, 1000.0));
        LocalDateTime ini = LocalDateTime.of(2026, 7, 10, 10, 0);
        g.reservar("R1", "S1", "Ana", ini, ini.plusHours(2));
        g.reservar("R2", "S1", "Luz", ini.plusDays(3), ini.plusDays(3).plusHours(2));

        assertEquals(2000.0, g.cancelar("R1", ini.minusHours(24)));
        assertEquals(1000.0, g.cancelar("R2", ini.plusDays(3).minusHours(5)));
    }

    @Test
    @DisplayName("Rechaza duraciones no enteras o negativas")
    void duracionInvalida() {
        GestorCoworking g = new GestorCoworking();
        g.registrarSala(new Sala("S1", 4, 1000.0));
        LocalDateTime ini = LocalDateTime.of(2026, 7, 10, 10, 0);
        assertThrows(IllegalArgumentException.class, () -> g.reservar("R1", "S1", "Ana", ini, ini.plusMinutes(90)));
    }
}
