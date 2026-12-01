package ar.unrn;

import java.io.IOException;
import java.nio.charset.Charset;
import java.nio.file.Files;
import java.nio.file.NoSuchFileException;
import java.nio.file.Path;

public class NormalizadorTexto {
    public void normalizar(Path origen, Charset charsetOrigen, Path destino, Charset charsetDestino, FormatoSalto salto)
            throws IOException {
        if (origen == null || charsetOrigen == null || destino == null || charsetDestino == null || salto == null) {
            throw new IllegalArgumentException("Ningún parámetro puede ser nulo");
        }
        if (!Files.isRegularFile(origen)) {
            throw new NoSuchFileException(origen.toString());
        }
        String contenido = Files.readString(origen, charsetOrigen);
        String lf = contenido.replace("\r\n", "\n").replace("\r", "\n");
        String resultado = (salto == FormatoSalto.CRLF) ? lf.replace("\n", "\r\n") : lf;
        if (destino.getParent() != null) {
            Files.createDirectories(destino.getParent());
        }
        Files.writeString(destino, resultado, charsetDestino);
    }
}
