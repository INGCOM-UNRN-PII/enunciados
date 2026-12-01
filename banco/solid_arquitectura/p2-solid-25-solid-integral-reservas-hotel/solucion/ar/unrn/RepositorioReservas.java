package ar.unrn;

import java.util.List;

public interface RepositorioReservas {
    void guardar(Reserva reserva);
    List<Reserva> listar();
}
