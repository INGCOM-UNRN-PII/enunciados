package ar.unrn;

import java.util.Objects;

public class MaquinaExpendedora {
    private int stock;
    private EstadoMaquina estado;

    public MaquinaExpendedora(int stockInicial) {
        if (stockInicial < 0) throw new IllegalArgumentException("Stock negativo");
        this.stock = stockInicial;
        this.estado = stockInicial > 0 ? new SinMoneda() : new SinStock();
    }

    public String insertarMoneda() { return estado.insertarMoneda(this); }
    public String expulsarMoneda() { return estado.expulsarMoneda(this); }
    public String dispensar() { return estado.dispensar(this); }
    public int stock() { return stock; }
    public String nombreEstado() { return estado.nombre(); }

    public void cambiarEstado(EstadoMaquina nuevo) {
        this.estado = Objects.requireNonNull(nuevo);
    }

    public void descontarStock() {
        if (stock <= 0) throw new IllegalStateException("Sin stock");
        stock--;
    }
}
