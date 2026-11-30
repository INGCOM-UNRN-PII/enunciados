package ar.unrn;

import java.io.IOException;
import java.io.RandomAccessFile;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

public class AlmacenClaveValor {
    private static final byte OP_PUT = 1;
    private static final byte OP_DEL = 2;

    private final Path archivo;
    private final Map<String, Long> indice = new HashMap<>();

    public AlmacenClaveValor(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        this.archivo = archivo;
        reconstruirIndice();
    }

    private void reconstruirIndice() {
        if (Files.notExists(archivo)) {
            return;
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "r")) {
            long len = raf.length();
            while (raf.getFilePointer() < len) {
                long offset = raf.getFilePointer();
                byte op = raf.readByte();
                String clave = raf.readUTF();
                if (op == OP_PUT) {
                    raf.readUTF();
                    indice.put(clave, offset);
                } else if (op == OP_DEL) {
                    indice.remove(clave);
                } else {
                    throw new IllegalStateException("Operación desconocida en archivo: " + op);
                }
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public void poner(String clave, String valor) {
        if (clave == null || clave.isBlank() || valor == null) {
            throw new IllegalArgumentException("Clave y valor son obligatorios");
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "rw")) {
                long offset = raf.length();
                raf.seek(offset);
                raf.writeByte(OP_PUT);
                raf.writeUTF(clave);
                raf.writeUTF(valor);
                indice.put(clave, offset);
            }
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public Optional<String> obtener(String clave) {
        if (clave == null) return Optional.empty();
        Long offset = indice.get(clave);
        if (offset == null) {
            return Optional.empty();
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "r")) {
            raf.seek(offset);
            raf.readByte();
            raf.readUTF();
            return Optional.of(raf.readUTF());
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public boolean eliminar(String clave) {
        if (clave == null || !indice.containsKey(clave)) {
            return false;
        }
        try (RandomAccessFile raf = new RandomAccessFile(archivo.toFile(), "rw")) {
            raf.seek(raf.length());
            raf.writeByte(OP_DEL);
            raf.writeUTF(clave);
            indice.remove(clave);
            return true;
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }

    public int tamanio() {
        return indice.size();
    }
}
