package ar.unrn;
public class SinStock implements EstadoMaquina {
    @Override public String insertarMoneda(MaquinaExpendedora m) { throw new UnsupportedOperationException("Completar"); }
    @Override public String expulsarMoneda(MaquinaExpendedora m) { throw new UnsupportedOperationException("Completar"); }
    @Override public String dispensar(MaquinaExpendedora m) { throw new UnsupportedOperationException("Completar"); }
    @Override public String nombre() { return "SIN_STOCK"; }
}
