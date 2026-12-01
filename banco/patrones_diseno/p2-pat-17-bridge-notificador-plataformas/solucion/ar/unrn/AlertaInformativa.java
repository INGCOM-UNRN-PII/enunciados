package ar.unrn;

public class AlertaInformativa extends AlertaSistema {
    public AlertaInformativa(CanalEnvio canal) {
        super(canal);
    }

    @Override
    public String enviar(String mensaje) {
        if (mensaje == null || mensaje.isBlank()) throw new IllegalArgumentException("Mensaje inválido");
        return canal.despachar("INFO", mensaje);
    }
}
