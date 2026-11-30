package ar.unrn;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;

public class ImportadorMovimientos {
    public ResultadoImportacion importar(Path archivo) {
        if (archivo == null) {
            throw new IllegalArgumentException("El archivo no puede ser nulo");
        }
        if (Files.notExists(archivo)) {
            return new ResultadoImportacion(List.of(), List.of());
        }
        List<Movimiento> validos = new ArrayList<>();
        List<ErrorLinea> errores = new ArrayList<>();
        try {
            List<String> lineas = Files.readAllLines(archivo, StandardCharsets.UTF_8);
            for (int i = 0; i < lineas.size(); i++) {
                String raw = lineas.get(i);
                int numLinea = i + 1;
                if (raw.isBlank()) {
                    continue;
                }
                String[] partes = raw.split(";");
                if (partes.length != 3) {
                    errores.add(new ErrorLinea(numLinea, raw, "Cantidad de columnas inválida"));
                    continue;
                }
                LocalDate fecha;
                try {
                    fecha = LocalDate.parse(partes[0].trim());
                } catch (DateTimeParseException e) {
                    errores.add(new ErrorLinea(numLinea, raw, "Fecha inválida"));
                    continue;
                }
                String concepto = partes[1].trim();
                if (concepto.isEmpty()) {
                    errores.add(new ErrorLinea(numLinea, raw, "Concepto vacío"));
                    continue;
                }
                double monto;
                try {
                    monto = Double.parseDouble(partes[2].trim());
                    if (!Double.isFinite(monto)) {
                        errores.add(new ErrorLinea(numLinea, raw, "Monto no finito"));
                        continue;
                    }
                } catch (NumberFormatException e) {
                    errores.add(new ErrorLinea(numLinea, raw, "Monto numérico inválido"));
                    continue;
                }
                validos.add(new Movimiento(fecha, concepto, monto));
            }
            return new ResultadoImportacion(validos, errores);
        } catch (IOException e) {
            throw new UncheckedIOException(e);
        }
    }
}
