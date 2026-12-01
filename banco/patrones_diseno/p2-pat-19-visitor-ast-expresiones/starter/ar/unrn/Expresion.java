package ar.unrn;

public interface Expresion {
    <T> T aceptar(VisitanteExpresion<T> visitante);
}
