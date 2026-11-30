package ar.unrn;
import java.util.Objects;
public class Resta implements Expresion {
    private final Expresion izq, der;
    public Resta(Expresion izq, Expresion der) {
        this.izq = Objects.requireNonNull(izq);
        this.der = Objects.requireNonNull(der);
    }
    @Override public double evaluar() { return izq.evaluar() - der.evaluar(); }
    @Override public String infija() { return "(" + izq.infija() + " - " + der.infija() + ")"; }
}
