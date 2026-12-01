package ar.unrn;

public record EventoAuditoria(String usuario, String accion, String recurso, long timestampEpoch) {
    public EventoAuditoria {
        // TODO: validar
    }
}
