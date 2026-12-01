package ar.unrn;

import java.time.LocalDateTime;
import java.util.List;

public class GestorCoworking {

    public void registrarSala(Sala sala) {
        throw new UnsupportedOperationException("Completar");
    }

    public Reserva reservar(String id, String codigoSala, String cliente, LocalDateTime inicio, LocalDateTime fin) {
        throw new UnsupportedOperationException("Completar");
    }

    public double cancelar(String idReserva, LocalDateTime momentoCancelacion) {
        throw new UnsupportedOperationException("Completar");
    }

    public List<Reserva> reservasDeSala(String codigoSala) {
        throw new UnsupportedOperationException("Completar");
    }
}
