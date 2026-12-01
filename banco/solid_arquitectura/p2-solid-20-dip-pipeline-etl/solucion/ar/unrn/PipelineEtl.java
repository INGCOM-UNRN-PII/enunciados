package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class PipelineEtl<T, R> {
    private final ExtractorDatos<T> extractor;
    private final TransformadorDatos<T, R> transformador;
    private final CargadorDatos<R> cargador;

    public PipelineEtl(ExtractorDatos<T> extractor, TransformadorDatos<T, R> transformador, CargadorDatos<R> cargador) {
        this.extractor = Objects.requireNonNull(extractor);
        this.transformador = Objects.requireNonNull(transformador);
        this.cargador = Objects.requireNonNull(cargador);
    }

    public ResultadoEtl ejecutar() {
        List<T> origen = extractor.extraer();
        List<R> salida = new ArrayList<>();
        int descartados = 0;
        for (T item : origen) {
            R transformado = transformador.transformar(item);
            if (transformado == null) {
                descartados++;
            } else {
                salida.add(transformado);
            }
        }
        cargador.cargar(List.copyOf(salida));
        return new ResultadoEtl(origen.size(), salida.size(), descartados);
    }
}
