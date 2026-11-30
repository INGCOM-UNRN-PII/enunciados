package ar.unrn;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;


@DisplayName("Simulación del main completo")
public class CadenaAppTest {


    @Test
    @DisplayName("Con argumentos que puede recibir")
    public void mainSimulado() {
        /////////////
        String entradaBase = "Hola Mundo!";
        String entradaAdicional = "Adios Mundo!";
        char caracter = '0';
        /////////////
        char[] cadenaBase = CadenaApp.cadenaComoArreglo(entradaBase);
        char[] cadenaAdicional = CadenaApp.cadenaComoArreglo(entradaAdicional);
        char[] cadenaAmpliada = Cadena.ampliar(cadenaBase, cadenaBase.length * 3);
        System.out.println("Las cadenas a utilizar:");
        System.out.printf("Base %s%n", CadenaApp.muestraArreglo(cadenaBase));
        System.out.printf("Adicional %s%n", CadenaApp.muestraArreglo(cadenaAdicional));
        System.out.printf("Ampliada: %s%n", CadenaApp.muestraArreglo(cadenaAmpliada));
        Cadena.concatena(cadenaAmpliada, cadenaAdicional);
        System.out.printf("Concatenadas: %s%n", CadenaApp.muestraArreglo(cadenaAmpliada));
        System.out.println("### Carácter a contar");
        int ocurrencias = Cadena.contarCaracter(cadenaBase, caracter);
        System.out.printf("El caracter '%c', aparece '%d' veces en la cadena%n", caracter, ocurrencias);
        System.out.println("### Carácter a remover");
        Cadena.removerCaracter(cadenaBase, caracter);
        System.out.printf("Primera cadena después de remover el carácter: %s%n", CadenaApp.muestraArreglo(cadenaBase));
        Cadena.removerCaracter(cadenaAmpliada, '\0');
        System.out.printf("Cadena ampliada después limpiar: %s%n", CadenaApp.muestraArreglo(cadenaAmpliada));
        System.out.printf("Ampliada queda %s%n", CadenaApp.arregloComoCadena(cadenaAmpliada));
        Cadena.ampliar(cadenaAmpliada, Cadena.largo(cadenaAmpliada));
        System.out.printf("Ampliada queda %s%n", CadenaApp.muestraArreglo(cadenaAmpliada));
        // Ojo que no funciona como test mas allá de indicar excepciones, los resultados individuales no son comparados
    }
}
