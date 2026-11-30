package ar.unrn;

public class NotificacionEmail extends Notificacion {
    @Override
    protected String formatear(String destinatario, String mensaje) {
        return "EMAIL a " + destinatario + ": " + mensaje;
    }

    @Override
    protected String transmitir(String payload) {
        return "[SMTP] " + payload;
    }
}
