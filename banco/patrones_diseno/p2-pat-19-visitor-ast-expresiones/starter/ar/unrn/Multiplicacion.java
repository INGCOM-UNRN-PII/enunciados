package ar.unrn;

public record Multiplicacion(Expresion izquierda, Expresion derecha) implements Expresion {
    @Override public <T> T aceptar(VisitanteExpresion<T> visitante) { throw new UnsupportedOperationException("Completar"); }
}
