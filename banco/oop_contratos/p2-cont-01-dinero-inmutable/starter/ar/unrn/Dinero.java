package ar.unrn;

public final class Dinero {
    private Dinero() {}

    public static Dinero deCentavos(long centavos, Moneda moneda) {
        throw new UnsupportedOperationException("Completar");
    }

    public long centavos() { throw new UnsupportedOperationException("Completar"); }
    public Moneda moneda() { throw new UnsupportedOperationException("Completar"); }
    public Dinero sumar(Dinero otro) { throw new UnsupportedOperationException("Completar"); }
    public Dinero restar(Dinero otro) { throw new UnsupportedOperationException("Completar"); }
    public Dinero multiplicar(int factor) { throw new UnsupportedOperationException("Completar"); }
}
