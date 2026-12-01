package ar.unrn;

import java.util.Objects;

public abstract class AlertaSistema {
    protected final CanalEnvio canal;

    protected AlertaSistema(CanalEnvio canal) {
        this.canal = Objects.requireNonNull(canal);
    }

    public abstract String enviar(String mensaje);
}
