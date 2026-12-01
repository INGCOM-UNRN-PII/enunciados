package ar.unrn;

import java.util.List;

public class RepositorioAuditoriaMemoria implements RepositorioAuditoria {
    @Override
    public void guardar(EventoAuditoria evento) { throw new UnsupportedOperationException("Completar"); }
    @Override
    public List<EventoAuditoria> todos() { throw new UnsupportedOperationException("Completar"); }
}
