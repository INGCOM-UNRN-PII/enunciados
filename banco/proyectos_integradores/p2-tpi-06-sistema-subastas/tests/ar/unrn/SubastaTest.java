package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.Optional;
import static org.junit.jupiter.api.Assertions.*;

class SubastaTest {

    @Test
    @DisplayName("Acepta ofertas superadoras y adjudica al cerrar")
    void ofertasYCierre() {
        Subasta s = new Subasta("Notebook", 1000.0);
        s.ofertar("Ana", 1000.0);
        s.ofertar("Luis", 1250.0);
        assertEquals(2, s.historial().size());
        assertEquals(Optional.of(new Oferta("Luis", 1250.0)), s.cerrar());
    }

    @Test
    @DisplayName("Rechaza ofertas por debajo del base o no superadoras")
    void ofertasInvalidas() {
        Subasta s = new Subasta("Monitor", 500.0);
        assertThrows(SubastaException.class, () -> s.ofertar("Ana", 499.0));
        s.ofertar("Ana", 500.0);
        assertThrows(SubastaException.class, () -> s.ofertar("Luis", 500.0));
    }

    @Test
    @DisplayName("No permite ofertar ni volver a cerrar una subasta cerrada")
    void subastaCerrada() {
        Subasta s = new Subasta("Silla", 200.0);
        assertEquals(Optional.empty(), s.cerrar());
        assertThrows(SubastaException.class, () -> s.ofertar("Ana", 300.0));
        assertThrows(SubastaException.class, s::cerrar);
    }

    @Test
    @DisplayName("El historial devuelto es inmutable")
    void historialInmutable() {
        Subasta s = new Subasta("Mesa", 100.0);
        s.ofertar("Ana", 150.0);
        assertThrows(UnsupportedOperationException.class, () -> s.historial().add(new Oferta("X", 999)));
    }
}
