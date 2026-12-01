package ar.unrn;

public class PipelineException extends Exception {
    public PipelineException(String etapa, int indiceEtapa, Throwable causa) {
        super("Fallo en etapa '" + etapa + "' (indice " + indiceEtapa + ")", causa);
        throw new UnsupportedOperationException("Completar");
    }

    public String etapa() {
        throw new UnsupportedOperationException("Completar");
    }

    public int indiceEtapa() {
        throw new UnsupportedOperationException("Completar");
    }
}
