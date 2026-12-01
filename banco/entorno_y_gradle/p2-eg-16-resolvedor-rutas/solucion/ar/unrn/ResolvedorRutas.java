package ar.unrn;

import java.nio.file.Path;
import java.util.Locale;

public class ResolvedorRutas {
    public static Path resolverRecurso(Path base, String relativo) {
        if (base == null || relativo == null || relativo.isBlank()) {
            throw new IllegalArgumentException("Base y ruta relativa son obligatorias");
        }
        Path relPath = Path.of(relativo);
        if (relPath.isAbsolute()) {
            throw new IllegalArgumentException("No se permiten rutas absolutas: " + relativo);
        }
        Path baseNorm = base.toAbsolutePath().normalize();
        Path resuelta = baseNorm.resolve(relPath).normalize();
        if (!resuelta.startsWith(baseNorm)) {
            throw new IllegalArgumentException("La ruta escapa del directorio base: " + relativo);
        }
        return resuelta;
    }

    public static String extension(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        Path nombrePath = archivo.getFileName();
        if (nombrePath == null) {
            return "";
        }
        String nombre = nombrePath.toString();
        int idx = nombre.lastIndexOf('.');
        if (idx <= 0 || idx == nombre.length() - 1) {
            return "";
        }
        return nombre.substring(idx + 1).toLowerCase(Locale.ROOT);
    }
}
