package ar.unrn;

public record Numero(int valor) implements Expresion {
    @Override public <T> T aceptar(VisitanteExpresion<T> visitante) { return visitante.visitarNumero(this); }
}
