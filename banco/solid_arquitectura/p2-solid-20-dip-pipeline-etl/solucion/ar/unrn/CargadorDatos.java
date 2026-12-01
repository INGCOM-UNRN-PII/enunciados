package ar.unrn;

import java.util.List;

public interface CargadorDatos<R> {
    void cargar(List<R> registros);
}
