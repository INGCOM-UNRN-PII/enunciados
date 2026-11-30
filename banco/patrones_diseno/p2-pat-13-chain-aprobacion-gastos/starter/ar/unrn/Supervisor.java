package ar.unrn;
public class Supervisor extends AprobadorGasto {
    @Override protected boolean puedeAprobar(SolicitudGasto s) { throw new UnsupportedOperationException("Completar"); }
    @Override protected String nombreRol() { return "Supervisor"; }
}
