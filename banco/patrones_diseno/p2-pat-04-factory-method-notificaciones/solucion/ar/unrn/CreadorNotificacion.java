package ar.unrn;

public abstract class CreadorNotificacion {
    protected abstract Notificacion crearNotificacion();

    public String enviarAlerta(String destino, String mensaje) {
        if (destino == null || destino.isBlank() || mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("Destino y mensaje son obligatorios");
        }
        return crearNotificacion().enviar(destino, mensaje);
    }
}
