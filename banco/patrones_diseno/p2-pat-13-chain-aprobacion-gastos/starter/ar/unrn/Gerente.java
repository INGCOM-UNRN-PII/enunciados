package ar.unrn;
public class Gerente extends AprobadorGasto {
    @Override protected boolean puedeAprobar(SolicitudGasto s) { throw new UnsupportedOperationException("Completar"); }
    @Override protected String nombreRol() { return "Gerente"; }
}
