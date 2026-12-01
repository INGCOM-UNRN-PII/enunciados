package ar.unrn;

public class PipelineEtl<T, R> {
    public PipelineEtl(ExtractorDatos<T> extractor, TransformadorDatos<T, R> transformador, CargadorDatos<R> cargador) {
        throw new UnsupportedOperationException("Completar");
    }

    public ResultadoEtl ejecutar() {
        throw new UnsupportedOperationException("Completar");
    }
}
