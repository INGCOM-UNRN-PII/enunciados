package ar.unrn;

public class CanalEmail implements CanalEnvio {
    @Override
    public String despachar(String titulo, String cuerpo) {
        return "[EMAIL] " + titulo + ": " + cuerpo;
    }
}
