package ar.unrn;

import java.util.Objects;

public class ModuloRecepcion {
    private final AgendadorTurnos agendador;
    private final CanceladorTurnos cancelador;

    public ModuloRecepcion(AgendadorTurnos agendador, CanceladorTurnos cancelador) {
        this.agendador = Objects.requireNonNull(agendador);
        this.cancelador = Objects.requireNonNull(cancelador);
    }

    public Turno registrar(String paciente, String especialidad, String fechaHora) {
        return agendador.agendar(paciente, especialidad, fechaHora);
    }

    public boolean anular(String id) {
        return cancelador.cancelar(id);
    }
}
