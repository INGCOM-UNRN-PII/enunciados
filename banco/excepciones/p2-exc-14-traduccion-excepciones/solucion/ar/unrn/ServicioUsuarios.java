package ar.unrn;

import java.io.IOException;

public class ServicioUsuarios {
    private final RepositorioDatos repositorio;

    public ServicioUsuarios(RepositorioDatos repositorio) {
        if (repositorio == null) {
            throw new IllegalArgumentException("Repositorio nulo");
        }
        this.repositorio = repositorio;
    }

    public int leerEdad(String id) {
        try {
            String raw = repositorio.obtenerDato(id);
            if (raw == null) {
                throw new AccesoDatosException("Dato nulo para id " + id);
            }
            int edad = Integer.parseInt(raw.trim());
            if (edad < 0) {
                throw new AccesoDatosException("Edad negativa para id " + id);
            }
            return edad;
        } catch (IOException | NumberFormatException e) {
            throw new AccesoDatosException("Error leyendo edad para id " + id, e);
        }
    }
}
