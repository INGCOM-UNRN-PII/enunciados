package ar.unrn;

import java.util.List;
import java.util.Optional;

public class AgendaMedicaMemoria implements ConsultorTurnos, AgendadorTurnos, CanceladorTurnos {
    @Override
    public Turno agendar(String paciente, String especialidad, String fechaHora) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public boolean cancelar(String id) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public List<Turno> listarPorPaciente(String paciente) {
        throw new UnsupportedOperationException("Completar");
    }

    @Override
    public Optional<Turno> buscarPorId(String id) {
        throw new UnsupportedOperationException("Completar");
    }
}
