package ar.unrn;

public class AlertaInformativa extends AlertaSistema {
    public AlertaInformativa(CanalEnvio canal) { super(canal); }
    @Override public String enviar(String mensaje) { throw new UnsupportedOperationException("Completar"); }
}
