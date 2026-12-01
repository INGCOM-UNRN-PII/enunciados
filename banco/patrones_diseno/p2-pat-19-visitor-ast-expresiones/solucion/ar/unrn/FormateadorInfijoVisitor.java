package ar.unrn;

public class FormateadorInfijoVisitor implements VisitanteExpresion<String> {
    @Override public String visitarNumero(Numero n) { return String.valueOf(n.valor()); }
    @Override public String visitarSuma(Suma s) { return "(" + s.izquierda().aceptar(this) + " + " + s.derecha().aceptar(this) + ")"; }
    @Override public String visitarMultiplicacion(Multiplicacion m) { return "(" + m.izquierda().aceptar(this) + " * " + m.derecha().aceptar(this) + ")"; }
}
