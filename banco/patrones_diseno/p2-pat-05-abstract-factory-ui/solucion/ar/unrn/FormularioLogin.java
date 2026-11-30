package ar.unrn;

import java.util.Objects;

public class FormularioLogin {
    private final Boton boton;
    private final CuadroTexto cuadro;

    public FormularioLogin(FabricaComponentesUI fabrica) {
        Objects.requireNonNull(fabrica);
        this.boton = fabrica.crearBoton();
        this.cuadro = fabrica.crearCuadroTexto();
    }

    public String renderizar() {
        return cuadro.renderizar("Usuario") + " " + boton.renderizar("Ingresar");
    }
}
