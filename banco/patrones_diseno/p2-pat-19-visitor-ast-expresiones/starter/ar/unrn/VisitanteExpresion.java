package ar.unrn;

public interface VisitanteExpresion<T> {
    T visitarNumero(Numero n);
    T visitarSuma(Suma s);
    T visitarMultiplicacion(Multiplicacion m);
}
