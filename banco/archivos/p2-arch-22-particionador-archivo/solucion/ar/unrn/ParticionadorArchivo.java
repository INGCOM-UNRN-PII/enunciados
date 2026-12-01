package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ParticionadorArchivo {
    public List<Path> particionar(Path origen, Path directorioSalida, int maxLineasPorParte) throws IOException {
        if (origen == null || directorioSalida == null || maxLineasPorParte < 1) {
            throw new IllegalArgumentException("Parámetros inválidos");
        }
        if (!Files.isRegularFile(origen)) {
            throw new NoSuchFileException(origen.toString());
        }
        Files.createDirectories(directorioSalida);

        List<Path> partes = new ArrayList<>();
        try (BufferedReader br = Files.newBufferedReader(origen, StandardCharsets.UTF_8)) {
            String linea;
            int nroParte = 0;
            int enParte = 0;
            BufferedWriter bw = null;
            try {
                while ((linea = br.readLine()) != null) {
                    if (bw == null || enParte == maxLineasPorParte) {
                        if (bw != null) {
                            bw.close();
                        }
                        nroParte++;
                        Path p = directorioSalida.resolve(String.format("parte-%03d.txt", nroParte));
                        partes.add(p);
                        bw = Files.newBufferedWriter(p, StandardCharsets.UTF_8);
                        enParte = 0;
                    }
                    bw.write(linea);
                    bw.write('\n');
                    enParte++;
                }
            } finally {
                if (bw != null) {
                    bw.close();
                }
            }
        }
        return partes;
    }
}
