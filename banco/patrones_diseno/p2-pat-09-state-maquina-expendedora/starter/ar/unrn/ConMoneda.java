package ar.unrn;
public class ConMoneda implements EstadoMaquina {
    @Override public String insertarMoneda(MaquinaExpendedora m) { throw new UnsupportedOperationException("Completar"); }
    @Override public String expulsarMoneda(MaquinaExpendedora m) { throw new UnsupportedOperationException("Completar"); }
    @Override public String dispensar(MaquinaExpendedora m) { throw new UnsupportedOperationException("Completar"); }
    @Override public String nombre() { return "CON_MONEDA"; }
}
