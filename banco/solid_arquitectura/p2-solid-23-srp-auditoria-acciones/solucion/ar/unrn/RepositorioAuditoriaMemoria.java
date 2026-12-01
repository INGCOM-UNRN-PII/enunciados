package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class RepositorioAuditoriaMemoria implements RepositorioAuditoria {
    private final List<EventoAuditoria> eventos = new ArrayList<>();

    @Override
    public void guardar(EventoAuditoria evento) {
        eventos.add(evento);
    }

    @Override
    public List<EventoAuditoria> todos() {
        return List.copyOf(eventos);
    }
}
