package ar.unrn;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;

public class SecuenciaVentana<T> implements Iterable<List<T>> {
    private final List<T> elementos;
    private final int tamanioVentana;

    public SecuenciaVentana(List<T> elementos, int tamanioVentana) {
        if (elementos == null || tamanioVentana < 1) {
            throw new IllegalArgumentException("Lista no nula y tamaño de ventana >= 1");
        }
        this.elementos = new ArrayList<>(elementos);
        this.tamanioVentana = tamanioVentana;
    }

    @Override
    public Iterator<List<T>> iterator() {
        return new Iterator<>() {
            private int indice = 0;

            @Override
            public boolean hasNext() {
                return indice + tamanioVentana <= elementos.size();
            }

            @Override
            public List<T> next() {
                if (!hasNext()) {
                    throw new NoSuchElementException("No hay más ventanas");
                }
                List<T> ventana = List.copyOf(elementos.subList(indice, indice + tamanioVentana));
                indice++;
                return ventana;
            }
        };
    }
}
