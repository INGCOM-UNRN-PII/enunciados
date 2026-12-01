package ar.unrn;

public class PipelineException extends Exception {
    private final String etapa;
    private final int indiceEtapa;

    public PipelineException(String etapa, int indiceEtapa, Throwable causa) {
        super("Fallo en etapa '" + etapa + "' (indice " + indiceEtapa + ")", causa);
        this.etapa = etapa;
        this.indiceEtapa = indiceEtapa;
    }

    public String etapa() {
        return etapa;
    }

    public int indiceEtapa() {
        return indiceEtapa;
    }
}
