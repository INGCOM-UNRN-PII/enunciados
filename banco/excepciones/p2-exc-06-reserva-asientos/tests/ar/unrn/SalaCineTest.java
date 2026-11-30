package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class SalaCineTest {
    @Test
    @DisplayName("Reserva y libera asientos actualizando disponibilidad")
    void reservaYLibera() throws AsientoOcupadoException {
        SalaCine sala = new SalaCine(5);
        sala.reservar(1);
        sala.reservar(5);
        assertEquals(3, sala.disponibles());
        sala.liberar(1);
        assertEquals(4, sala.disponibles());
    }

    @Test
    @DisplayName("Lanza AsientoOcupadoException al reservar dos veces")
    void asientoOcupado() throws AsientoOcupadoException {
        SalaCine sala = new SalaCine(3);
        sala.reservar(2);
        assertThrows(AsientoOcupadoException.class, () -> sala.reservar(2));
    }

    @Test
    @DisplayName("Lanza AsientoInexistenteException fuera de rango")
    void asientoInexistente() {
        SalaCine sala = new SalaCine(3);
        assertThrows(AsientoInexistenteException.class, () -> sala.reservar(0));
        assertThrows(AsientoInexistenteException.class, () -> sala.liberar(4));
    }

    @Test
    @DisplayName("Rechaza sala con cantidad de asientos no positiva")
    void salaInvalida() {
        assertThrows(IllegalArgumentException.class, () -> new SalaCine(0));
    }
}
