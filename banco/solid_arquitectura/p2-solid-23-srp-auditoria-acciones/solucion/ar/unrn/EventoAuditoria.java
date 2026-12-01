package ar.unrn;

public record EventoAuditoria(String usuario, String accion, String recurso, long timestampEpoch) {
    public EventoAuditoria {
        if (usuario == null || usuario.isBlank() || accion == null || accion.isBlank() || recurso == null || recurso.isBlank()) {
            throw new IllegalArgumentException("Campos de auditoría obligatorios");
        }
    }
}
