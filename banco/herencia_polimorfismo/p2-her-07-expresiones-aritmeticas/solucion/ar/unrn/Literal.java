package ar.unrn;
public class Literal implements Expresion {
    private final double valor;
    public Literal(double valor) { this.valor = valor; }
    @Override public double evaluar() { return valor; }
    @Override public String infija() { return Double.toString(valor); }
}
