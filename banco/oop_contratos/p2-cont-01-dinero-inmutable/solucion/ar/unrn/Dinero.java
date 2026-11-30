package ar.unrn;

import java.util.Objects;

public final class Dinero {
    private final long centavos;
    private final Moneda moneda;

    private Dinero(long centavos, Moneda moneda) {
        if (moneda == null) {
            throw new IllegalArgumentException("La moneda es obligatoria");
        }
        if (centavos < 0) {
            throw new IllegalArgumentException("El monto no puede ser negativo");
        }
        this.centavos = centavos;
        this.moneda = moneda;
    }

    public static Dinero deCentavos(long centavos, Moneda moneda) {
        return new Dinero(centavos, moneda);
    }

    public long centavos() { return centavos; }
    public Moneda moneda() { return moneda; }

    public Dinero sumar(Dinero otro) {
        validarMismaMoneda(otro);
        return new Dinero(this.centavos + otro.centavos, this.moneda);
    }

    public Dinero restar(Dinero otro) {
        validarMismaMoneda(otro);
        if (this.centavos < otro.centavos) {
            throw new IllegalArgumentException("Resultado negativo no permitido");
        }
        return new Dinero(this.centavos - otro.centavos, this.moneda);
    }

    public Dinero multiplicar(int factor) {
        if (factor < 0) {
            throw new IllegalArgumentException("Factor negativo no permitido");
        }
        return new Dinero(this.centavos * factor, this.moneda);
    }

    private void validarMismaMoneda(Dinero otro) {
        if (otro == null || this.moneda != otro.moneda) {
            throw new IllegalArgumentException("Las monedas deben coincidir");
        }
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Dinero dinero)) return false;
        return centavos == dinero.centavos && moneda == dinero.moneda;
    }

    @Override
    public int hashCode() {
        return Objects.hash(centavos, moneda);
    }
}
