package ar.unrn;

import java.util.List;

public class ResultadoPipeline {
    private final String valorFinal;
    private final List<String> errores;

    public ResultadoPipeline(String valorFinal, List<String> errores) {
        this.valorFinal = valorFinal;
        this.errores = List.copyOf(errores);
    }

    public String valorFinal() {
        return valorFinal;
    }

    public List<String> errores() {
        return errores;
    }
}
