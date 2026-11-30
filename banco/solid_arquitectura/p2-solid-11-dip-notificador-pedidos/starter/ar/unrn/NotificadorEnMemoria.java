package ar.unrn;
import java.util.List;
public class NotificadorEnMemoria implements PuertoNotificacion {
    @Override public void notificar(String destinatario, String mensaje) { throw new UnsupportedOperationException("Completar"); }
    public List<String> mensajesEnviados() { throw new UnsupportedOperationException("Completar"); }
}
