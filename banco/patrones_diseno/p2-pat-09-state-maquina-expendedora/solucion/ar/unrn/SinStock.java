package ar.unrn;
public class SinStock implements EstadoMaquina {
    @Override public String insertarMoneda(MaquinaExpendedora m) { return "Máquina sin stock"; }
    @Override public String expulsarMoneda(MaquinaExpendedora m) { return "No hay moneda"; }
    @Override public String dispensar(MaquinaExpendedora m) { return "Máquina sin stock"; }
    @Override public String nombre() { return "SIN_STOCK"; }
}
