package ar.unrn;

public class CanalPush implements CanalEnvio {
    @Override
    public String despachar(String titulo, String cuerpo) {
        return "[PUSH] " + titulo + " - " + cuerpo;
    }
}
