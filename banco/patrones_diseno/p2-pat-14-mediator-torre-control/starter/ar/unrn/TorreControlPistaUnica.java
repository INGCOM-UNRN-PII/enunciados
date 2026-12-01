package ar.unrn;

import java.util.List;

public class TorreControlPistaUnica implements TorreControl {
    @Override public void registrar(Aeronave aeronave) { throw new UnsupportedOperationException("Completar"); }
    @Override public boolean solicitarAterrizaje(Aeronave aeronave) { throw new UnsupportedOperationException("Completar"); }
    @Override public void liberarPista(Aeronave aeronave) { throw new UnsupportedOperationException("Completar"); }
    public List<String> historial() { throw new UnsupportedOperationException("Completar"); }
}
