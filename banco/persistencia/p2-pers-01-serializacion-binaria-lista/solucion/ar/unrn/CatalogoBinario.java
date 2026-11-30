package ar.unrn;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class CatalogoBinario {
    public void guardar(Path archivo, List<Producto> productos) {
        if (archivo == null || productos == null) {
            throw new IllegalArgumentException("Archivo y lista son obligatorios");
        }
        try {
            if (archivo.getParent() != null) {
                Files.createDirectories(archivo.getParent());
            }
            try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(archivo))) {
                oos.writeObject(new ArrayList<>(productos));
            }
        } catch (IOException e) {
            throw new PersistenciaException("Error al guardar catálogo binario", e);
        }
    }

    @SuppressWarnings("unchecked")
    public List<Producto> cargar(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        if (Files.notExists(archivo)) {
            return List.of();
        }
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(archivo))) {
            Object obj = ois.readObject();
            if (!(obj instanceof List<?> lista)) {
                throw new PersistenciaException("Formato binario inesperado");
            }
            List<Producto> resultado = new ArrayList<>(lista.size());
            for (Object item : lista) {
                if (!(item instanceof Producto p)) {
                    throw new PersistenciaException("Elemento inesperado en catálogo");
                }
                resultado.add(p);
            }
            return resultado;
        } catch (IOException | ClassNotFoundException e) {
            throw new PersistenciaException("Error al cargar catálogo binario", e);
        }
    }
}
