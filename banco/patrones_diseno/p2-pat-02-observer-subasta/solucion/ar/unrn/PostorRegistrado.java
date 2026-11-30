package ar.unrn;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class PostorRegistrado implements ObservadorSubasta {
    private final String nombre;
    private final List<String> log = new ArrayList<>();

    public PostorRegistrado(String nombre) {
        if (nombre == null || nombre.isBlank()) throw new IllegalArgumentException("Nombre obligatorio");
        this.nombre = nombre;
    }

    public String nombre() { return nombre; }

    @Override
    public void actualizar(String articulo, Oferta nuevaOferta) {
        log.add(String.format(Locale.US, "%s:%s:%.2f", articulo, nuevaOferta.postor(), nuevaOferta.monto()));
    }

    public List<String> notificaciones() {
        return List.copyOf(log);
    }
}
