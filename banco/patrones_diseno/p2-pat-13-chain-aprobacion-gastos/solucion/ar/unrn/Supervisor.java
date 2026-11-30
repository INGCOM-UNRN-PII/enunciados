package ar.unrn;
public class Supervisor extends AprobadorGasto {
    @Override protected boolean puedeAprobar(SolicitudGasto s) { return s.monto() <= 1000.0; }
    @Override protected String nombreRol() { return "Supervisor"; }
}
