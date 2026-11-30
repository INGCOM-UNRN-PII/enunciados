package ar.unrn;

public class NotificacionSms extends Notificacion {
    @Override
    protected String formatear(String destinatario, String mensaje) {
        if (mensaje.length() > 160) {
            throw new IllegalArgumentException("SMS supera los 160 caracteres");
        }
        return "SMS a " + destinatario + ": " + mensaje;
    }

    @Override
    protected String transmitir(String payload) {
        return "[GSM] " + payload;
    }
}
