package ar.unrn;

public class AlertaUrgente extends AlertaSistema {
    public AlertaUrgente(CanalEnvio canal) { super(canal); }
    @Override public String enviar(String mensaje) { throw new UnsupportedOperationException("Completar"); }
}
