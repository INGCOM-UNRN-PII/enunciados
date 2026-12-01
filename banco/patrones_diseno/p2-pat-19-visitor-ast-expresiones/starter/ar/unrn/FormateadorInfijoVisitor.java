package ar.unrn;

public class FormateadorInfijoVisitor implements VisitanteExpresion<String> {
    @Override public String visitarNumero(Numero n) { throw new UnsupportedOperationException("Completar"); }
    @Override public String visitarSuma(Suma s) { throw new UnsupportedOperationException("Completar"); }
    @Override public String visitarMultiplicacion(Multiplicacion m) { throw new UnsupportedOperationException("Completar"); }
}
