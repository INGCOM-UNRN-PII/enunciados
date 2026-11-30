package ar.unrn.infraestructura;

import ar.unrn.dominio.*;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class RepositorioTurnosMemoria implements RepositorioTurnos {
    private final List<Turno> turnos = new ArrayList<>();

    @Override
    public void guardar(Turno turno) {
        turnos.add(turno);
    }

    @Override
    public boolean existeEnHorario(LocalDateTime fechaHora) {
        return turnos.stream().anyMatch(t -> t.fechaHora().equals(fechaHora));
    }

    @Override
    public List<Turno> listarTodos() {
        return List.copyOf(turnos);
    }
}
