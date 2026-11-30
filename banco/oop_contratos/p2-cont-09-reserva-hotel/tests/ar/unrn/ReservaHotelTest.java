package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class ReservaHotelTest {

    private final LocalDate ingreso = LocalDate.of(2026, 7, 10);
    private final LocalDate egreso = LocalDate.of(2026, 7, 13);

    @Test
    @DisplayName("Calcula el costo total según cantidad de noches")
    void costoTotal() {
        ReservaHotel r = new ReservaHotel("Ana", 4, 2, ingreso, egreso, 10000);
        assertEquals(30000, r.costoTotalCentavos());
        assertEquals(EstadoReserva.PENDIENTE, r.estado());
    }

    @Test
    @DisplayName("No permite cambiar huéspedes luego de confirmar")
    void noModificaConfirmada() {
        ReservaHotel r = new ReservaHotel("Ana", 4, 2, ingreso, egreso, 10000);
        r.cambiarHuespedes(3);
        r.confirmar();
        assertThrows(IllegalStateException.class, () -> r.cambiarHuespedes(4));
    }

    @Test
    @DisplayName("No permite cancelar dos veces ni confirmar una cancelada")
    void transicionesInvalidas() {
        ReservaHotel r = new ReservaHotel("Ana", 4, 2, ingreso, egreso, 10000);
        r.cancelar();
        assertThrows(IllegalStateException.class, r::cancelar);
        assertThrows(IllegalStateException.class, r::confirmar);
    }

    @Test
    @DisplayName("Rechaza superar capacidad o estadía de 0 noches")
    void rechazaInvariantes() {
        assertThrows(IllegalArgumentException.class,
            () -> new ReservaHotel("Ana", 2, 3, ingreso, egreso, 10000));
        assertThrows(IllegalArgumentException.class,
            () -> new ReservaHotel("Ana", 2, 2, ingreso, ingreso, 10000));
    }
}
