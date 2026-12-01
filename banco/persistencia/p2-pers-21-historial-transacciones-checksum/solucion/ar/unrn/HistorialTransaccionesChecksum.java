package ar.unrn;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;
import java.util.zip.CRC32;

public class HistorialTransaccionesChecksum {
    private final Path archivo;

    public HistorialTransaccionesChecksum(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo);
    }

    public void registrar(TransaccionRegistrada tx) throws IOException {
        Objects.requireNonNull(tx);
        if (tx.id() == null || tx.id().isBlank() || tx.cuenta() == null || tx.cuenta().isBlank()) {
            throw new IllegalArgumentException("Transacción inválida");
        }
        String payload = tx.id() + "|" + tx.cuenta() + "|" + tx.monto();
        long crc = calcularCrc32(payload);
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        Files.writeString(archivo, payload + "|" + crc + "\n", StandardCharsets.UTF_8, StandardOpenOption.CREATE, StandardOpenOption.APPEND);
    }

    public List<TransaccionRegistrada> leerTodas() throws IOException {
        if (!Files.exists(archivo)) return List.of();
        List<TransaccionRegistrada> lista = new ArrayList<>();
        for (String linea : Files.readAllLines(archivo, StandardCharsets.UTF_8)) {
            if (linea.isBlank()) continue;
            int ultimoPipe = linea.lastIndexOf('|');
            if (ultimoPipe <= 0) throw new CorrupcionDatosException("Formato inválido");
            String payload = linea.substring(0, ultimoPipe);
            String crcStr = linea.substring(ultimoPipe + 1);
            try {
                long crcLeido = Long.parseLong(crcStr);
                if (crcLeido != calcularCrc32(payload)) {
                    throw new CorrupcionDatosException("Checksum inválido en línea: " + linea);
                }
                String[] partes = payload.split("\\|", 3);
                if (partes.length != 3) throw new CorrupcionDatosException("Campos incompletos");
                lista.add(new TransaccionRegistrada(partes[0], partes[1], Double.parseDouble(partes[2])));
            } catch (NumberFormatException e) {
                throw new CorrupcionDatosException("Error numérico en línea");
            }
        }
        return lista;
    }

    private long calcularCrc32(String payload) {
        CRC32 crc = new CRC32();
        crc.update(payload.getBytes(StandardCharsets.UTF_8));
        return crc.getValue();
    }
}
