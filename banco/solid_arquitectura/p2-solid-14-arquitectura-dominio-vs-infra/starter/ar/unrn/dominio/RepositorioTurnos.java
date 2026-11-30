package ar.unrn.dominio;
import java.time.LocalDateTime;
import java.util.List;
public interface RepositorioTurnos {
    void guardar(Turno turno);
    boolean existeEnHorario(LocalDateTime fechaHora);
    List<Turno> listarTodos();
}
