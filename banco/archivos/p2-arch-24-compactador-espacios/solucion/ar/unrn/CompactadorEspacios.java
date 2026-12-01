package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class CompactadorEspacios {
    public int compactar(Path origen, Path destino, boolean omitirVacias) throws IOException {
        if (origen == null || destino == null) {
            throw new IllegalArgumentException("Las rutas no pueden ser nulas");
        }
        if (!Files.isRegularFile(origen)) {
            throw new NoSuchFileException(origen.toString());
        }
        if (destino.getParent() != null) {
            Files.createDirectories(destino.getParent());
        }

        int escritas = 0;
        try (BufferedReader br = Files.newBufferedReader(origen, StandardCharsets.UTF_8);
             BufferedWriter bw = Files.newBufferedWriter(destino, StandardCharsets.UTF_8)) {
            String linea;
            while ((linea = br.readLine()) != null) {
                String compacta = linea.trim().replaceAll("\\s+", " ");
                if (omitirVacias && compacta.isEmpty()) {
                    continue;
                }
                bw.write(compacta);
                bw.write('\n');
                escritas++;
            }
        }
        return escritas;
    }
}
