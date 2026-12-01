package ar.unrn;

public record Numero(int valor) implements Expresion {
    @Override public <T> T aceptar(VisitanteExpresion<T> visitante) { throw new UnsupportedOperationException("Completar"); }
}
