package ar.unrn;
import java.util.Objects;
public abstract class DecoradorBebida implements Bebida {
    protected final Bebida base;
    protected DecoradorBebida(Bebida base) {
        this.base = Objects.requireNonNull(base, "La bebida base no puede ser nula");
    }
}
