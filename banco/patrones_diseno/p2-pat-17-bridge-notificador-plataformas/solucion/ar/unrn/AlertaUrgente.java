package ar.unrn;

import java.util.Locale;

public class AlertaUrgente extends AlertaSistema {
    public AlertaUrgente(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public String enviar(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) throw new IllegalArgumentException("Mensaje inválido");
        return canal.despachar("URGENTE", mensaje.toUpperCase(Locale.ROOT));
    }
}
