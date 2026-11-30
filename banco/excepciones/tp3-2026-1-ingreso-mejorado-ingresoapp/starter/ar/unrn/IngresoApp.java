package ar.unrn;

import java.nio.charset.Charset;
import java.util.Scanner;

/**
 * Implementen las siguientes funciones a partir sus prototipos.
 */
public class IngresoApp {


    /**
     * Solicita al usuario un número entero, repitiendo la solicitud hasta un máximo de 'intentos' veces.
     *
     * @param mensaje  es lo que se le mostrara al usuario para solicitar el número entero.
     * @param intentos es la cantidad de intentos permitidos para obtener un entero válido.
     * @return El número entero válido ingresado por el usuario.
     * @throws NoMasIntentosException Si el usuario no ingresa un entero válido
     *                                después de 'intentos' intentos.
     */
    public static int obtieneEntero(String mensaje, int intentos)
            throws NoMasIntentosException {
        throw new NoMasIntentosException("Sin implementar");
    }

    /**
     * Solicita al usuario un número entero dentro de un rango específico, repitiendo la solicitud
     * hasta un máximo de 'intentos' veces.
     *
     * @param mensaje  es lo que se le mostrara al usuario para solicitar el número entero.
     * @param intentos es la cantidad de intentos permitidos para obtener un entero válido.
     * @param minimo   El valor mínimo permitido para el entero ingresado.
     * @param maximo   El valor máximo permitido para el entero ingresado.
     * @return El número entero válido ingresado por el usuario, dentro del rango especificado.
     * @throws NoMasIntentosException Si el usuario no ingresa un entero válido dentro del rango
     *                                después de 'intentos' intentos.
     */
    public static int obtieneEntero(String mensaje, int intentos,
                                    int minimo, int maximo)
            throws NoMasIntentosException {
        throw new NoMasIntentosException("Sin implementar");
    }

    /**
     * Punto de entrada del ejercicio.
     *
     * @param args argumentos de invocación
     */
    public static void main(String[] args) {
        try {
            String mensajeNumero = "Ingrese un numero entero:";
            int numero = obtieneEntero(mensajeNumero, INTENTOS_POR_DEFECTO);
            System.out.println("Numero ingresado: " + numero);

            String mensajeRango = "Ingrese un numero entre 1 y 100:";
            int numeroRango = obtieneEntero(mensajeRango,
                    INTENTOS_POR_DEFECTO, VALOR_MINIMO_EJEMPLO,
                    VALOR_MAXIMO_EJEMPLO);
            System.out.println("Numero en rango ingresado: " + numeroRango);
        } catch (NoMasIntentosException e) {
            System.out.println("Error: " + e.getMessage());
        }
    }
}
