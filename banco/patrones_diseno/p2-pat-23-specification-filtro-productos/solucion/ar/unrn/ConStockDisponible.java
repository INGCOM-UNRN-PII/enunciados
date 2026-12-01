package ar.unrn;

public class ConStockDisponible implements Especificacion<Producto> {
    @Override public boolean cumple(Producto p) { return p.stock() > 0; }
}
