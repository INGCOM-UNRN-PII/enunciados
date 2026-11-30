package ar.unrn;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;

public class ImportadorProductos {
    public List<ProductoImportado> importar(Path archivo) throws IOException {
        if (archivo == null || !Files.exists(archivo)) {
            throw new IllegalArgumentException("El archivo no existe");
        }
        List<String> lineas = Files.readAllLines(archivo);
        List<ProductoImportado> productos = new ArrayList<>();
        for (String linea : lineas) {
            if (linea.isBlank()) continue;
            String[] p = linea.split("\\|", -1);
            if (p.length != 3 || p[0].isBlank() || p[1].isBlank()) {
                throw new IllegalArgumentException("Línea inválida: " + linea);
            }
            double precio;
            try {
                precio = Double.parseDouble(p[2].trim());
            } catch (NumberFormatException e) {
                throw new IllegalArgumentException("Precio inválido: " + p[2], e);
            }
            if (precio <= 0) {
                throw new IllegalArgumentException("Precio debe ser positivo: " + precio);
            }
            productos.add(new ProductoImportado(p[0].trim(), p[1].trim(), precio));
        }
        return productos;
    }
}
