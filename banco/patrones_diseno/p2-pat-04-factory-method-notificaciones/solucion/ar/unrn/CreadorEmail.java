package ar.unrn;
public class CreadorEmail extends CreadorNotificacion {
    @Override protected Notificacion crearNotificacion() { return new NotificacionEmail(); }
}
