package ar.unrn;

import java.util.List;

public class ResultadoParseoEventos {
    private final List<EventoSistema> eventos;
    private final List<ParseoDetalladoException> errores;

    public ResultadoParseoEventos(List<EventoSistema> eventos, List<ParseoDetalladoException> errores) {
        this.eventos = List.copyOf(eventos);
        this.errores = List.copyOf(errores);
    }

    public List<EventoSistema> eventos() {
        return eventos;
    }

    public List<ParseoDetalladoException> errores() {
        return errores;
    }
}
