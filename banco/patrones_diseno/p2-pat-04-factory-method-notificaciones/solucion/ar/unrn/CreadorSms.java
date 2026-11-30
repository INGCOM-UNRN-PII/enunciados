package ar.unrn;
public class CreadorSms extends CreadorNotificacion {
    @Override protected Notificacion crearNotificacion() { return new NotificacionSms(); }
}
