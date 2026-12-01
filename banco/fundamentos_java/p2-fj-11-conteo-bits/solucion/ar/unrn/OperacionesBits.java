package ar.unrn;

public class OperacionesBits {
    public static int contarBitsEnUno(int n) {
        int cont = 0;
        int x = n;
        while (x != 0) {
            x &= (x - 1);
            cont++;
        }
        return cont;
    }

    public static boolean esPotenciaDeDos(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    public static int distanciaHamming(int a, int b) {
        return contarBitsEnUno(a ^ b);
    }
}
