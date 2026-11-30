package ar.unrn;

public class NotificacionEmail extends Notificacion {
    @Override protected String formatear(String destinatario, String mensaje) { throw new UnsupportedOperationException("Completar"); }
    @Override protected String transmitir(String payload) { throw new UnsupportedOperationException("Completar"); }
}
