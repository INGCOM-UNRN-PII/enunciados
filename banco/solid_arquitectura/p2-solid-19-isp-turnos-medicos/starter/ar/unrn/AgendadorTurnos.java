package ar.unrn;

public interface AgendadorTurnos {
    Turno agendar(String paciente, String especialidad, String fechaHora);
}
