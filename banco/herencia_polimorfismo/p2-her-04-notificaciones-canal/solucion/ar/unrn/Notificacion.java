package ar.unrn;

public abstract class Notificacion {
    public final String enviar(String destinatario, String mensaje) {
        if (destinatario == null || destinatario.isBlank() || mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("Destinatario y mensaje obligatorios");
        }
        String payload = formatear(destinatario, mensaje);
        return transmitir(payload);
    }

    protected abstract String formatear(String destinatario, String mensaje);
    protected abstract String transmitir(String payload);
}
