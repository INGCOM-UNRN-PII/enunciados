package ar.unrn;
public class NotificacionSms implements Notificacion {
    @Override public String enviar(String destino, String mensaje) { return "[SMS a " + destino + "] " + mensaje; }
}
