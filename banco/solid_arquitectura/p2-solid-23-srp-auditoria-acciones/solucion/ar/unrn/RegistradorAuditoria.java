package ar.unrn;

import java.util.Objects;

public class RegistradorAuditoria {
    private final RepositorioAuditoria repositorio;

    public RegistradorAuditoria(RepositorioAuditoria repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio);
    }

    public void registrar(String usuario, String accion, String recurso, long timestampEpoch) {
        repositorio.guardar(new EventoAuditoria(usuario, accion, recurso, timestampEpoch));
    }
}
