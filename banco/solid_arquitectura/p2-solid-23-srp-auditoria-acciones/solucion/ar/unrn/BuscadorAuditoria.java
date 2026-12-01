package ar.unrn;

import java.util.List;
import java.util.Objects;

public class BuscadorAuditoria {
    private final RepositorioAuditoria repositorio;

    public BuscadorAuditoria(RepositorioAuditoria repositorio) {
        this.repositorio = Objects.requireNonNull(repositorio);
    }

    public List<EventoAuditoria> porUsuario(String usuario) {
        return repositorio.todos().stream()
                .filter(e -> e.usuario().equals(usuario))
                .toList();
    }

    public List<EventoAuditoria> porRangoTiempo(long desdeInclusive, long hastaInclusive) {
        return repositorio.todos().stream()
                .filter(e -> e.timestampEpoch() >= desdeInclusive && e.timestampEpoch() <= hastaInclusive)
                .toList();
    }
}
