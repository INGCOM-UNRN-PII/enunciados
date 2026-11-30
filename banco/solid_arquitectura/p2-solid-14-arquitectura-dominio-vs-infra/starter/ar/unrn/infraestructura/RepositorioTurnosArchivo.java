package ar.unrn.infraestructura;
import ar.unrn.dominio.*;
import java.nio.file.Path;
import java.time.LocalDateTime;
import java.util.List;
public class RepositorioTurnosArchivo implements RepositorioTurnos {
    public RepositorioTurnosArchivo(Path archivo) { throw new UnsupportedOperationException("Completar"); }
    @Override public void guardar(Turno turno) { throw new UnsupportedOperationException("Completar"); }
    @Override public boolean existeEnHorario(LocalDateTime fechaHora) { throw new UnsupportedOperationException("Completar"); }
    @Override public List<Turno> listarTodos() { throw new UnsupportedOperationException("Completar"); }
}
