package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class ComparadorArchivos {
    public List<DiferenciaLinea> comparar(Path archivoA, Path archivoB) throws IOException {
        if (archivoA == null || archivoB == null) {
            throw new IllegalArgumentException("Las rutas no pueden ser nulas");
        }
        if (!Files.isRegularFile(archivoA)) {
            throw new NoSuchFileException(archivoA.toString());
        }
        if (!Files.isRegularFile(archivoB)) {
            throw new NoSuchFileException(archivoB.toString());
        }

        List<DiferenciaLinea> diffs = new ArrayList<>();
        try (BufferedReader ra = Files.newBufferedReader(archivoA, StandardCharsets.UTF_8);
             BufferedReader rb = Files.newBufferedReader(archivoB, StandardCharsets.UTF_8)) {
            int nro = 1;
            while (true) {
                String la = ra.readLine();
                String lb = rb.readLine();
                if (la == null && lb == null) {
                    break;
                }
                if (!Objects.equals(la, lb)) {
                    diffs.add(new DiferenciaLinea(nro, la, lb));
                }
                nro++;
            }
        }
        return diffs;
    }
}
