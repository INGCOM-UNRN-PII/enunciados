package ar.unrn;
public class Gerente extends AprobadorGasto {
    @Override protected boolean puedeAprobar(SolicitudGasto s) { return s.monto() <= 5000.0; }
    @Override protected String nombreRol() { return "Gerente"; }
}
