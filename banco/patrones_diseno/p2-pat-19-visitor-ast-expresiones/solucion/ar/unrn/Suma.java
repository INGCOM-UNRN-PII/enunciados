package ar.unrn;

public record Suma(Expresion izquierda, Expresion derecha) implements Expresion {
    @Override public <T> T aceptar(VisitanteExpresion<T> visitante) { return visitante.visitarSuma(this); }
}
