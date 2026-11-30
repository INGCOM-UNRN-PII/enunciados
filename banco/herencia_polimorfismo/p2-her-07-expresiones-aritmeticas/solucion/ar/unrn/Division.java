package ar.unrn;
import java.util.Objects;
public class Division implements Expresion {
    private final Expresion izq, der;
    public Division(Expresion izq, Expresion der) {
        this.izq = Objects.requireNonNull(izq);
        this.der = Objects.requireNonNull(der);
    }
    @Override public double evaluar() {
        double d = der.evaluar();
        if (d == 0.0) throw new ArithmeticException("División por cero");
        return izq.evaluar() / d;
    }
    @Override public String infija() { return "(" + izq.infija() + " / " + der.infija() + ")"; }
}
