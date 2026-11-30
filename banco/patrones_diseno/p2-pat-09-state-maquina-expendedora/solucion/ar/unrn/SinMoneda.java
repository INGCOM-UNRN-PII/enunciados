package ar.unrn;
public class SinMoneda implements EstadoMaquina {
    @Override public String insertarMoneda(MaquinaExpendedora m) {
        m.cambiarEstado(new ConMoneda());
        return "Moneda aceptada";
    }
    @Override public String expulsarMoneda(MaquinaExpendedora m) { return "No hay moneda"; }
    @Override public String dispensar(MaquinaExpendedora m) { return "Inserte una moneda primero"; }
    @Override public String nombre() { return "SIN_MONEDA"; }
}
