package ar.unrn;

import java.util.List;
import java.util.Optional;

public interface ConsultorTurnos {
    List<Turno> listarPorPaciente(String paciente);
    Optional<Turno> buscarPorId(String id);
}
