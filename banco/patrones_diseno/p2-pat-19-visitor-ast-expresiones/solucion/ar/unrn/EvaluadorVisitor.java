package ar.unrn;

public class EvaluadorVisitor implements VisitanteExpresion<Integer> {
    @Override public Integer visitarNumero(Numero n) { return n.valor(); }
    @Override public Integer visitarSuma(Suma s) { return s.izquierda().aceptar(this) + s.derecha().aceptar(this); }
    @Override public Integer visitarMultiplicacion(Multiplicacion m) { return m.izquierda().aceptar(this) * m.derecha().aceptar(this); }
}
