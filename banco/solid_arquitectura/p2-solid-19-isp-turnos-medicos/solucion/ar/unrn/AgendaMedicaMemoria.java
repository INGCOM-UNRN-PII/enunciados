package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

public class AgendaMedicaMemoria implements ConsultorTurnos, AgendadorTurnos, CanceladorTurnos {
    private final List<Turno> turnos = new ArrayList<>();
    private int secuencia = 0;

    @Override
    public Turno agendar(String paciente, String especialidad, String fechaHora) {
        if (paciente == null || paciente.isBlank() || especialidad == null || especialidad.isBlank() || fechaHora == null || fechaHora.isBlank()) {
            throw new IllegalArgumentException("Datos de turno inválidos");
        }
        boolean ocupado = turnos.stream().anyMatch(t -> t.especialidad().equals(especialidad) && t.fechaHora().equals(fechaHora));
        if (ocupado) {
            throw new IllegalStateException("Horario ya ocupado");
        }
        secuencia++;
        Turno turno = new Turno("TURNO-" + secuencia, paciente, especialidad, fechaHora);
        turnos.add(turno);
        return turno;
    }

    @Override
    public boolean cancelar(String id) {
        return turnos.removeIf(t -> t.id().equals(id));
    }

    @Override
    public List<Turno> listarPorPaciente(String paciente) {
        return turnos.stream().filter(t -> t.paciente().equals(paciente)).toList();
    }

    @Override
    public Optional<Turno> buscarPorId(String id) {
        return turnos.stream().filter(t -> t.id().equals(id)).findFirst();
    }
}
