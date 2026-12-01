package ar.unrn;

public abstract class AlertaSistema {
    protected final CanalEnvio canal;
    protected AlertaSistema(CanalEnvio canal) { this.canal = canal; }
    public abstract String enviar(String mensaje);
}
