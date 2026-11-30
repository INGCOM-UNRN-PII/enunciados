package ar.unrn;
public abstract class CreadorNotificacion {
    protected abstract Notificacion crearNotificacion();
    public String enviarAlerta(String destino, String mensaje) { throw new UnsupportedOperationException("Completar"); }
}
