package ar.unrn;
public class Director extends AprobadorGasto {
    @Override protected boolean puedeAprobar(SolicitudGasto s) { return s.monto() <= 20000.0; }
    @Override protected String nombreRol() { return "Director"; }
}
