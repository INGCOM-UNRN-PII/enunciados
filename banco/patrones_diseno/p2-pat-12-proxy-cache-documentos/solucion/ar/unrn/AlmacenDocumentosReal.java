package ar.unrn;

import java.util.Map;
import java.util.Objects;

public class AlmacenDocumentosReal implements AlmacenDocumentos {
    private final Map<String, String> documentos;
    private int lecturasReales = 0;

    public AlmacenDocumentosReal(Map<String, String> documentos) {
        this.documentos = Map.copyOf(Objects.requireNonNull(documentos));
    }

    @Override
    public String obtenerContenido(String idDocumento) {
        lecturasReales++;
        String contenido = documentos.get(idDocumento);
        if (contenido == null) {
            throw new IllegalArgumentException("Documento no encontrado: " + idDocumento);
        }
        return contenido;
    }

    public int cantidadLecturasReales() {
        return lecturasReales;
    }
}
