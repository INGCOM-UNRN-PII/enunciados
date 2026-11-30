package ar.unrn;
public abstract class AprobadorGasto {
    public AprobadorGasto establecerSiguiente(AprobadorGasto siguiente) { throw new UnsupportedOperationException("Completar"); }
    public String procesar(SolicitudGasto solicitud) { throw new UnsupportedOperationException("Completar"); }
    protected abstract boolean puedeAprobar(SolicitudGasto s);
    protected abstract String nombreRol();
}
