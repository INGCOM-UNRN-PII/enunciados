package ar.unrn.infraestructura;
import ar.unrn.dominio.*;
import java.time.LocalDateTime;
import java.util.List;
public class RepositorioTurnosMemoria implements RepositorioTurnos {
    @Override public void guardar(Turno turno) { throw new UnsupportedOperationException("Completar"); }
    @Override public boolean existeEnHorario(LocalDateTime fechaHora) { throw new UnsupportedOperationException("Completar"); }
    @Override public List<Turno> listarTodos() { throw new UnsupportedOperationException("Completar"); }
}
