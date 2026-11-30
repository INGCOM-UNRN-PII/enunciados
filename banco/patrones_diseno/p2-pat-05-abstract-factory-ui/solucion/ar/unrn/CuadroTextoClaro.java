package ar.unrn;
public class CuadroTextoClaro implements CuadroTexto {
    @Override public String renderizar(String p) { return "[TextoClaro:" + p + "]"; }
}
