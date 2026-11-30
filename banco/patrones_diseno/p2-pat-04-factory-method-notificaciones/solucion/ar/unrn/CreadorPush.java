package ar.unrn;
public class CreadorPush extends CreadorNotificacion {
    @Override protected Notificacion crearNotificacion() { return new NotificacionPush(); }
}
