package ar.unrn;
public abstract class DecoradorBebida implements Bebida {
    protected final Bebida base;
    protected DecoradorBebida(Bebida base) { this.base = base; }
}
