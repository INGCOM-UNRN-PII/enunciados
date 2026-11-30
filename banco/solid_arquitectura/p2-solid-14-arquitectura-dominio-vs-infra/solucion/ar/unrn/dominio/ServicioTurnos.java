package ar.unrn.dominio;

import java.time.LocalDateTime;
import java.util.Objects;

public class ServicioTurnos {
    private final RepositorioTurnos repositorio;

    public ServicioTurnos(RepositorioTurnos repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio);
    }

    public Turno reservar(String paciente, LocalDateTime fechaHora) {
        Turno turno = new Turno(paciente, fechaHora);
        if (repositorio.existeEnHorario(fechaHora)) {
            throw new IllegalStateException("Horario ocupado");
        }
        repositorio.guardar(turno);
        return turno;
    }
}
