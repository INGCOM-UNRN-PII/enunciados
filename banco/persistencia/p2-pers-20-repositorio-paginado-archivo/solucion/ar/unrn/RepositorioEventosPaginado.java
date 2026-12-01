package ar.unrn;

import java.io.BufferedReader;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class RepositorioEventosPaginado {
    private final Path archivo;

    public RepositorioEventosPaginado(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo);
    }

    public void agregar(String evento) throws IOException {
        if (evento == null || evento.isBlank() || evento.contains("\n")) {
            throw new IllegalArgumentException("Evento inválido");
        }
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        Files.writeString(archivo, evento + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public Pagina<String> leerPagina(int numeroPagina, int tamanioPagina) throws IOException {
        if (numeroPagina < 0 || tamanioPagina < 1) {
            throw new IllegalArgumentException("Parámetros de paginación inválidos");
        }
        if (!Files.exists(archivo)) {
            return new Pagina<>(numeroPagina, tamanioPagina, List.of(), false);
        }
        long saltar = (long) numeroPagina * tamanioPagina;
        List<String> elementos = new ArrayList<>();
        boolean tieneSiguiente = false;
        try (BufferedReader reader = Files.newBufferedReader(archivo, StandardCharsets.UTF_8)) {
            long idx = 0;
            String linea;
            while ((linea = reader.readLine()) != null) {
                if (idx < saltar) {
                    idx++;
                    continue;
                }
                if (elementos.size() < tamanioPagina) {
                    elementos.add(linea);
                } else {
                    tieneSiguiente = true;
                    break;
                }
                idx++;
            }
        }
        return new Pagina<>(numeroPagina, tamanioPagina, List.copyOf(elementos), tieneSiguiente);
    }
}
