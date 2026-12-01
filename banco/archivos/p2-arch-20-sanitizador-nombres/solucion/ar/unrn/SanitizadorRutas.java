package ar.unrn;

import java.nio.file.Path;

public class SanitizadorRutas {
    public String sanitizarNombre(String nombre) {
        if (nombre == null || nombre.isBlank()) {
            throw new IllegalArgumentException("El nombre no puede ser nulo ni vacío");
        }
        String limpio = nombre.trim()
                .replaceAll("[^a-zA-Z0-9._-]", "_")
                .replaceAll("_+", "_");
        if (limpio.isEmpty() || limpio.equals(".") || limpio.equals("..")
                || limpio.startsWith(".") || limpio.endsWith(".")) {
            throw new IllegalArgumentException("Nombre de archivo inválido: " + nombre);
        }
        return limpio;
    }

    public Path resolverSeguro(Path directorioBase, String rutaRelativa) {
        if (directorioBase == null || rutaRelativa == null || rutaRelativa.isBlank()) {
            throw new IllegalArgumentException("Base y ruta relativa son obligatorias");
        }
        Path baseNorm = directorioBase.toAbsolutePath().normalize();
        Path destino = baseNorm.resolve(rutaRelativa).normalize();
        if (!destino.startsWith(baseNorm)) {
            throw new SecurityException("Intento de path traversal detectado: " + rutaRelativa);
        }
        return destino;
    }
}
