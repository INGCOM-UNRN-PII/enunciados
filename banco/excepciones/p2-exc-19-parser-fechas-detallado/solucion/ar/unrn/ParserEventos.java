package ar.unrn;

import java.time.LocalDate;
import java.time.format.DateTimeParseException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;

public class ParserEventos {
    private static final Set<String> NIVELES = Set.of("INFO", "WARN", "ERROR");

    public EventoSistema parsearLinea(String linea, int numeroLinea) throws ParseoDetalladoException {
        if (linea == null || linea.isBlank()) {
            throw new ParseoDetalladoException(numeroLinea, "linea", "Línea vacía o nula", null);
        }
        String[] partes = linea.split(";", -1);
        if (partes.length != 3) {
            throw new ParseoDetalladoException(numeroLinea, "formato", "Cantidad de campos inválida", null);
        }
        LocalDate fecha;
        try {
            fecha = LocalDate.parse(partes[0].trim());
        } catch (DateTimeParseException ex) {
            throw new ParseoDetalladoException(numeroLinea, "fecha", "Fecha inválida", ex);
        }
        String nivel = partes[1].trim();
        if (!NIVELES.contains(nivel)) {
            throw new ParseoDetalladoException(numeroLinea, "nivel", "Nivel inválido", null);
        }
        String mensaje = partes[2].trim();
        if (mensaje.isEmpty()) {
            throw new ParseoDetalladoException(numeroLinea, "mensaje", "Mensaje vacío", null);
        }
        return new EventoSistema(fecha, nivel, mensaje);
    }

    public ResultadoParseoEventos parsearLote(List<String> lineas) {
        if (lineas == null) {
            throw new IllegalArgumentException("La lista de líneas no puede ser nula");
        }
        List<EventoSistema> eventos = new ArrayList<>();
        List<ParseoDetalladoException> errores = new ArrayList<>();
        for (int i = 0; i < lineas.size(); i++) {
            try {
                eventos.add(parsearLinea(lineas.get(i), i + 1));
            } catch (ParseoDetalladoException ex) {
                errores.add(ex);
            }
        }
        return new ResultadoParseoEventos(eventos, errores);
    }
}
