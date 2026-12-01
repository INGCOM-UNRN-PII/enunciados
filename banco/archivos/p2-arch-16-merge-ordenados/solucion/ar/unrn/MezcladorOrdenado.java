package ar.unrn;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class MezcladorOrdenado {
    public int mezclar(Path entradaA, Path entradaB, Path salida, boolean deduplicar) throws IOException {
        if (entradaA == null || entradaB == null || salida == null) {
            throw new IllegalArgumentException("Las rutas no pueden ser nulas");
        }
        if (!Files.isRegularFile(entradaA)) {
            throw new NoSuchFileException(entradaA.toString());
        }
        if (!Files.isRegularFile(entradaB)) {
            throw new NoSuchFileException(entradaB.toString());
        }
        if (salida.getParent() != null) {
            Files.createDirectories(salida.getParent());
        }

        int escritas = 0;
        String ultima = null;

        try (BufferedReader ra = Files.newBufferedReader(entradaA, StandardCharsets.UTF_8);
             BufferedReader rb = Files.newBufferedReader(entradaB, StandardCharsets.UTF_8);
             BufferedWriter w = Files.newBufferedWriter(salida, StandardCharsets.UTF_8)) {
            String la = ra.readLine();
            String lb = rb.readLine();

            while (la != null || lb != null) {
                String elegida;
                if (lb == null || (la != null && la.compareTo(lb) <= 0)) {
                    elegida = la;
                    la = ra.readLine();
                } else {
                    elegida = lb;
                    lb = rb.readLine();
                }

                if (!deduplicar || !elegida.equals(ultima)) {
                    w.write(elegida);
                    w.write('\n');
                    ultima = elegida;
                    escritas++;
                }
            }
        }
        return escritas;
    }
}
