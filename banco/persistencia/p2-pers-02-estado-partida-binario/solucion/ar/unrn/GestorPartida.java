package ar.unrn;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;

public class GestorPartida {
    public void guardarEstado(Path archivo, EstadoPartida estado) {
        if (archivo == null || estado == null) {
            throw new IllegalArgumentException("Archivo y estado son obligatorios");
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(archivo))) {
                oos.writeObject(estado);
            }
        } catch (IOException e) {
            throw new PersistenciaException("Error al guardar partida", e);
        }
    }

    public Optional<EstadoPartida> cargarEstado(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        if (Files.notExists(archivo)) {
            return Optional.empty();
        }
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(archivo))) {
            Object obj = ois.readObject();
            if (!(obj instanceof EstadoPartida estado)) {
                throw new PersistenciaException("El archivo no contiene un EstadoPartida válido");
            }
            return Optional.of(estado);
        } catch (IOException | ClassNotFoundException e) {
            throw new PersistenciaException("Error al leer partida guardada", e);
        }
    }

    public boolean eliminarGuardado(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        try {
            return Files.deleteIfExists(archivo);
        } catch (IOException e) {
            throw new PersistenciaException("No se pudo eliminar el guardado", e);
        }
    }
}
