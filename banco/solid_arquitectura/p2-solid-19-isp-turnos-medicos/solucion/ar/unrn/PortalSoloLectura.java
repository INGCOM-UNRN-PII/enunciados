package ar.unrn;

import java.util.Objects;

public class PortalSoloLectura {
    private final ConsultorTurnos consultor;

    public PortalSoloLectura(ConsultorTurnos consultor) {
        this.consultor = Objects.requireNonNull(consultor);
    }

    public int contarTurnosPaciente(String paciente) {
        return consultor.listarPorPaciente(paciente).size();
    }
}
