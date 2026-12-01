package ar.unrn;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Objects;
import java.util.Optional;

public class AlmacenCuentasBinario {
    private static final int TAM_REGISTRO = 13; // 4 (int) + 8 (double) + 1 (boolean)
    private final Path archivo;

    public AlmacenCuentasBinario(Path archivo) {
        this.archivo = Objects.requireNonNull(archivo);
    }

    public void escribirEnPosicion(int indice, CuentaBinaria cuenta) throws IOException {
        if (indice < 0) throw new IllegalArgumentException("Índice negativo");
        Objects.requireNonNull(cuenta);
        if (archivo.getParent() != null) Files.createDirectories(archivo.getParent());
        try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "rw")) {
            raf.seek((long) indice * TAM_REGISTRO);
            raf.writeInt(cuenta.id());
            raf.writeDouble(cuenta.saldo());
            raf.writeBoolean(cuenta.activo());
        }
    }

    public Optional<CuentaBinaria> leerEnPosicion(int indice) throws IOException {
        if (indice < 0) throw new IllegalArgumentException("Índice negativo");
        if (!Files.exists(archivo)) return Optional.empty();
        long offset = (long) indice * TAM_REGISTRO;
        try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "r")) {
            if (offset + TAM_REGISTRO > raf.length()) {
                return Optional.empty();
            }
            raf.seek(offset);
            int id = raf.readInt();
            double saldo = raf.readDouble();
            boolean activo = raf.readBoolean();
            return Optional.of(new CuentaBinaria(id, saldo, activo));
        }
    }

    public long cantidadRegistros() throws IOException {
        if (!Files.exists(archivo)) return 0;
        return Files.size(archivo) / TAM_REGISTRO;
    }
}
