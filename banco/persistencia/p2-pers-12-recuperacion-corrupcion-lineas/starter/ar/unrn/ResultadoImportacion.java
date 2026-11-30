package ar.unrn;

import java.util.List;

public record ResultadoImportacion(List<Movimiento> validos, List<ErrorLinea> errores) {
}
