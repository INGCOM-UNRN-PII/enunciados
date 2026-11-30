package ar.unrn;
public class NotificacionPush implements Notificacion {
    @Override public String enviar(String destino, String mensaje) { return "[PUSH a " + destino + "] " + mensaje; }
}
