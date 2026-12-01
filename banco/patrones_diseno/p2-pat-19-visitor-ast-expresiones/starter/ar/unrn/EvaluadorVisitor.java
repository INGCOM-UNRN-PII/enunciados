package ar.unrn;

public class EvaluadorVisitor implements VisitanteExpresion<Integer> {
    @Override public Integer visitarNumero(Numero n) { throw new UnsupportedOperationException("Completar"); }
    @Override public Integer visitarSuma(Suma s) { throw new UnsupportedOperationException("Completar"); }
    @Override public Integer visitarMultiplicacion(Multiplicacion m) { throw new UnsupportedOperationException("Completar"); }
}
