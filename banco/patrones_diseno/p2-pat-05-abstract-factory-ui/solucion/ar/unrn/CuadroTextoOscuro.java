package ar.unrn;
public class CuadroTextoOscuro implements CuadroTexto {
    @Override public String renderizar(String p) { return "[TextoOscuro:" + p + "]"; }
}
