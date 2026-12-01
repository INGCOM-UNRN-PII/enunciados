package ar.unrn;

import java.util.List;

public class PipelineTexto {
    private final List<FiltroTexto> filtros;

    public PipelineTexto(List<FiltroTexto> filtros) {
        if (filtros == null) {
            throw new IllegalArgumentException("La lista de filtros no puede ser nula");
        }
        for (FiltroTexto f : filtros) {
            if (f == null) {
                throw new IllegalArgumentException("Ningún filtro puede ser nulo");
            }
        }
        this.filtros = List.copyOf(filtros);
    }

    public String procesar(String entrada) {
        if (entrada == null) {
            throw new IllegalArgumentException("La entrada no puede ser nula");
        }
        String actual = entrada;
        for (FiltroTexto f : filtros) {
            actual = f.aplicar(actual);
        }
        return actual;
    }
}
