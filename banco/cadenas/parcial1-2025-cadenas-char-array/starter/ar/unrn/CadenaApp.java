package ar.unrn;

import java.util.Scanner;

public class CadenaApp {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese la primera cadena: ");
        String entrada = scanner.nextLine();
        char[] cadenaBase = cadenaComoArreglo(entrada);

        System.out.print("Ingrese la segunda cadena: ");
        entrada = scanner.nextLine();
        char[] cadenaAdicional = cadenaComoArreglo(entrada);

        System.out.println("Las cadenas ingresadas son:");
        System.out.println(muestraArreglo(cadenaBase));
        System.out.println(muestraArreglo(cadenaAdicional));

        char[] cadenaAmpliada = Cadena.ampliar(cadenaBase, cadenaBase.length * 2);
        System.out.println();
        System.out.println("Primera cadena ampliada: " + muestraArreglo(cadenaAmpliada));

        // Concatenar la segunda cadena a la primera
        Cadena.concatena(cadenaAmpliada, cadenaAdicional);
        System.out.printf("Cadenas concatenadas: %s%n", muestraArreglo(cadenaAmpliada));

        // Contar ocurrencias de un carácter en la primera cadena
        System.out.print("Ingrese el carácter a contar en la primera cadena: ");
        char caracter = scanner.nextLine().charAt(0);
        int ocurrencias = Cadena.contarCaracter(cadenaBase, caracter);
        System.out.printf("El caracter '%c', aparece '%d' veces en la cadena%n", caracter, ocurrencias);

        // Remover un carácter de la primera cadena
        System.out.print("Ingrese el carácter a remover de la primera cadena: ");
        caracter = scanner.nextLine().charAt(0);
        Cadena.removerCaracter(cadenaBase, caracter);
        System.out.printf("Primera cadena después de remover el carácter: %s%n", muestraArreglo(cadenaBase));
        scanner.close();

        Cadena.removerCaracter(cadenaAmpliada, '\0');
        System.out.printf("Cadena ampliada después limpiar: %s%n", muestraArreglo(cadenaAmpliada));
        System.out.printf("Ampliada y limpia queda %s%n", arregloComoCadena(cadenaAmpliada));
    }

    public static String muestraArreglo(char[] arreglo) {
        StringBuilder cadena = new StringBuilder(arreglo.length);
        cadena.append("char[] ");
        cadena.append(arreglo.length);
        cadena.append("/");
        try {
            cadena.append(Cadena.largo(arreglo));
        } catch (UnsupportedOperationException excepcion) {
            cadena.append("-");
        }
        cadena.append(" {");
        for (int i = 0; i < arreglo.length; i++) {
            if (arreglo[i] == '\0') {
                cadena.append("\\0");
            } else {
                cadena.append(arreglo[i]);
            }
            if (i < arreglo.length - 1) {
                cadena.append(", ");
            }
        }
        cadena.append('}');
        return cadena.toString();
    }


    public static String arregloComoCadena(char[] arreglo) {
        StringBuilder cadena = new StringBuilder(arreglo.length);
        for (int i = 0; i < Cadena.largo(arreglo); i++) {
            cadena.append(arreglo[i]);
        }
        return cadena.toString();
    }

    public static char[] cadenaComoArreglo(String cadena) {
        char[] arreglo = new char[(cadena.length() + 1)];
        for (int i = 0; i < cadena.length(); i++) {
            arreglo[i] = cadena.charAt(i);
        }
        arreglo[cadena.length()] = '\0';
        return arreglo;
    }
}