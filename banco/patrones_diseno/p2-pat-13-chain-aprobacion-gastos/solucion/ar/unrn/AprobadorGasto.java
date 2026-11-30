package ar.unrn;

import java.util.Objects;

public abstract class AprobadorGasto {
    private AprobadorGasto siguiente;

    public AprobadorGasto establecerSiguiente(AprobadorGasto siguiente) {
        this.siguiente = siguiente;
        return siguiente;
    }

    public String procesar(SolicitudGasto solicitud) {
        Objects.requireNonNull(solicitud);
        if (puedeAprobar(solicitud)) {
            return "Aprobado por " + nombreRol();
        }
        if (siguiente != null) {
            return siguiente.procesar(solicitud);
        }
        return "RECHAZADO: excede límites de aprobación";
    }

    protected abstract boolean puedeAprobar(SolicitudGasto s);
    protected abstract String nombreRol();
}
