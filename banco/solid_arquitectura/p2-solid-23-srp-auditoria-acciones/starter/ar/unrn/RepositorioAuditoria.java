package ar.unrn;

import java.util.List;

public interface RepositorioAuditoria {
    void guardar(EventoAuditoria evento);
    List<EventoAuditoria> todos();
}
