package ar.unrn;
import java.util.List;
import java.util.function.Function;
import java.util.function.Predicate;

public class UtilidadesLista {
    public static <T> List<T> filtrar(List<T> lista, Predicate<? super T> predicado) {
        throw new UnsupportedOperationException("Completar");
    }
    public static <T, R> List<R> mapear(List<T> lista, Function<? super T, ? extends R> transformador) {
        throw new UnsupportedOperationException("Completar");
    }
    public static <T> List<T> sinDuplicadosPreservandoOrden(List<T> lista) {
        throw new UnsupportedOperationException("Completar");
    }
}
