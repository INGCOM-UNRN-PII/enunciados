package ar.unrn;

import java.util.ArrayList;
import java.util.List;

public class ValidadorPedido {
    private final List<ReglaPedido> reglas;

    public ValidadorPedido(List<ReglaPedido> reglas) {
        if (reglas == null) throw new IllegalArgumentException("Reglas requeridas");
        this.reglas = List.copyOf(reglas);
    }

    public ResultadoValidacion validar(Pedido pedido) {
        if (pedido == null) throw new IllegalArgumentException("Pedido nulo");
        List<String> errores = new ArrayList<>();
        for (ReglaPedido r : reglas) {
            r.validar(pedido).ifPresent(errores::add);
        }
        return new ResultadoValidacion(errores);
    }
}
