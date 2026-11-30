package ar.unrn;
public class FabricaTemaOscuro implements FabricaComponentesUI {
    @Override public Boton crearBoton() { return new BotonOscuro(); }
    @Override public CuadroTexto crearCuadroTexto() { return new CuadroTextoOscuro(); }
}
