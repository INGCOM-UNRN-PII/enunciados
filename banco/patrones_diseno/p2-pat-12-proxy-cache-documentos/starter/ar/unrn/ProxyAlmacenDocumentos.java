package ar.unrn;
public class ProxyAlmacenDocumentos implements AlmacenDocumentos {
    public ProxyAlmacenDocumentos(AlmacenDocumentos real, String rolUsuario) { throw new UnsupportedOperationException("Completar"); }
    @Override public String obtenerContenido(String idDocumento) { throw new UnsupportedOperationException("Completar"); }
}
