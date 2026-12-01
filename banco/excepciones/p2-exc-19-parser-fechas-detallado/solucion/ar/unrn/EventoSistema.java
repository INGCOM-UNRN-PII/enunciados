package ar.unrn;

import java.time.LocalDate;

public class EventoSistema {
    private final LocalDate fecha;
    private final String nivel;
    private final String mensaje;

    public EventoSistema(LocalDate fecha, String nivel, String mensaje) {
        this.fecha = fecha;
        this.nivel = nivel;
        this.mensaje = mensaje;
    }

    public LocalDate fecha() {
        return fecha;
    }

    public String nivel() {
        return nivel;
    }

    public String mensaje() {
        return mensaje;
    }
}
