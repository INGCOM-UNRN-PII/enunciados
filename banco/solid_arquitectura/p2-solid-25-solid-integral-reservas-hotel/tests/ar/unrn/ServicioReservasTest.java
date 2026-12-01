package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class ServicioReservasTest {
    @Test
    @DisplayName("Crea reserva con tarifa estándar, persiste y notifica")
    void reservaEstandar() {
        var repo = new RepositorioReservasMemoria();
        List<Reserva> notificadas = new ArrayList<>();
        var servicio = new ServicioReservas(100.0, new TarifaEstandar(), repo, notificadas::add);
        Reserva r = servicio.crearReserva("Juan", 3);
        assertEquals(300.0, r.total(), 0.001);
        assertEquals(1, repo.listar().size());
        assertEquals(1, notificadas.size());
    }

    @Test
    @DisplayName("Aplica descuento en TarifaEstadiaLarga cuando alcanza mínimo de noches")
    void reservaEstadiaLarga() {
        var repo = new RepositorioReservasMemoria();
        var servicio = new ServicioReservas(100.0, new TarifaEstadiaLarga(5, 0.2), repo, r -> {});
        Reserva r = servicio.crearReserva("Ana", 5);
        assertEquals(400.0, r.total(), 0.001);
    }

    @Test
    @DisplayName("No aplica descuento si noches es menor al mínimo")
    void sinDescuentoPorPocasNoches() {
        var repo = new RepositorioReservasMemoria();
        var servicio = new ServicioReservas(100.0, new TarifaEstadiaLarga(5, 0.2), repo, r -> {});
        Reserva r = servicio.crearReserva("Ana", 4);
        assertEquals(400.0, r.total(), 0.001);
    }

    @Test
    @DisplayName("Valida noches >= 1 y huésped no blanco")
    void validaEntradas() {
        var servicio = new ServicioReservas(100.0, new TarifaEstandar(), new RepositorioReservasMemoria(), r -> {});
        assertThrows(IllegalArgumentException.class, () -> servicio.crearReserva("", 2));
        assertThrows(IllegalArgumentException.class, () -> servicio.crearReserva("Ana", 0));
    }
}
