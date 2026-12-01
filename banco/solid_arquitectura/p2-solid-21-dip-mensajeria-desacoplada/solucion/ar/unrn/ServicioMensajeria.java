package ar.unrn;

import java.util.List;
import java.util.Objects;

public class ServicioMensajeria {
    private final CanalMensajeria canal;
    private final int maxIntentos;

    public ServicioMensajeria(CanalMensajeria canal, int maxIntentos) {
        this.canal = Objects.requireNonNull(canal);
        if (maxIntentos < 1) {
            throw new IllegalArgumentException("maxIntentos debe ser >= 1");
        }
        this.maxIntentos = maxIntentos;
    }

    public ResumenCampana enviarCampana(List<String> destinatarios, String mensaje) {
        Objects.requireNonNull(destinatarios);
        if (mensaje == null || mensaje.isBlank()) {
            throw new IllegalArgumentException("Mensaje inválido");
        }
        int enviados = 0;
        int fallidos = 0;
        for (String dest : destinatarios) {
            if (dest == null || dest.isBlank()) {
                fallidos++;
                continue;
            }
            boolean exito = false;
            for (int i = 0; i < maxIntentos && !exito; i++) {
                exito = canal.enviar(dest, mensaje);
            }
            if (exito) enviados++;
            else fallidos++;
        }
        return new ResumenCampana(enviados, fallidos);
    }
}
