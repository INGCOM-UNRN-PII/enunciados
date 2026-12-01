package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class HistorialConductor {
    private final String nombre;
    private final List<Infraccion> infracciones = new ArrayList<>();

    public HistorialConductor(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre es obligatorio");
        }
        this.nombre = nombre.trim();
    }

    public void registrarInfraccion(Infraccion infraccion) {
        if (infraccion == null) {
            throw new IllegalArgumentException("La infracción no puede ser nula");
        }
        infracciones.add(infraccion);
    }

    public long totalMultasCentavos() {
        long total = 0;
        for (Infraccion inf : infracciones) {
            total += inf.calcularMultaCentavos();
        }
        return total;
    }

    public int totalPuntosDescontados() {
        int total = 0;
        for (Infraccion inf : infracciones) {
            total += inf.puntosDescontados();
        }
        return total;
    }

    public boolean licenciaSuspendida() {
        return totalPuntosDescontados() >= 20;
    }
}
