package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class NotificadorEnMemoria implements PuertoNotificacion {
    private final List<String> mensajes = new ArrayList<>();

    @Override
    public void notificar(String destinatario, String mensaje) {
        mensajes.add("PARA:" + destinatario + "|" + mensaje);
    }

    public List<String> mensajesEnviados() {
        return List.copyOf(mensajes);
    }
}
