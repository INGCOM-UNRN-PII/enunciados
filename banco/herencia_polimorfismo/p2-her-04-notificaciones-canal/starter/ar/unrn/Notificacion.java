package ar.unrn;

public abstract class Notificacion {
    public final String enviar(String destinatario, String mensaje) {
        throw new UnsupportedOperationException("Completar");
    }

    protected abstract String formatear(String destinatario, String mensaje);
    protected abstract String transmitir(String payload);
}
