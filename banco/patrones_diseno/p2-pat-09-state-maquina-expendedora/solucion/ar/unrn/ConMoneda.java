package ar.unrn;
public class ConMoneda implements EstadoMaquina {
    @Override public String insertarMoneda(MaquinaExpendedora m) { return "Ya hay una moneda insertada"; }
    @Override public String expulsarMoneda(MaquinaExpendedora m) {
        m.cambiarEstado(new SinMoneda());
        return "Moneda devuelta";
    }
    @Override public String dispensar(MaquinaExpendedora m) {
        m.descontarStock();
        if (m.stock() > 0) {
            m.cambiarEstado(new SinMoneda());
        } else {
            m.cambiarEstado(new SinStock());
        }
        return "Producto entregado";
    }
    @Override public String nombre() { return "CON_MONEDA"; }
}
