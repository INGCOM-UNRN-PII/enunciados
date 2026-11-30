package ar.unrn;
public class NotificacionEmail implements Notificacion {
    @Override public String enviar(String destino, String mensaje) { return "[EMAIL a " + destino + "] " + mensaje; }
}
