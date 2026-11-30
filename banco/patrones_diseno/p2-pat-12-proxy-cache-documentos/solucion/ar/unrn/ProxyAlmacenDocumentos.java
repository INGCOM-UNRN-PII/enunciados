package ar.unrn;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;

public class ProxyAlmacenDocumentos implements AlmacenDocumentos {
    private final AlmacenDocumentos real;
    private final String rolUsuario;
    private final Map<String, String> cache = new HashMap<>();

    public ProxyAlmacenDocumentos(AlmacenDocumentos real, String rolUsuario) {
        this.real = Objects.requireNonNull(real);
        this.rolUsuario = Objects.requireNonNull(rolUsuario);
    }

    @Override
    public String obtenerContenido(String idDocumento) {
        if (!"ADMIN".equalsIgnoreCase(rolUsuario) && !"LECTOR".equalsIgnoreCase(rolUsuario)) {
            throw new SecurityException("Acceso denegado");
        }
        if (cache.containsKey(idDocumento)) {
            return cache.get(idDocumento);
        }
        String contenido = real.obtenerContenido(idDocumento);
        cache.put(idDocumento, contenido);
        return contenido;
    }
}
