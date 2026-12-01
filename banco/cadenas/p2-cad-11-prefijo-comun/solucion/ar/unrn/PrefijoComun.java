package ar.unrn;

public class PrefijoComun {
    public static String prefijoComunMasLargo(String[] cadenas) {
        if (cadenas == null) {
            throw new IllegalArgumentException("Arreglo nulo");
        }
        if (cadenas.length == 0) {
            return "";
        }
        for (String c : cadenas) {
            if (c == null) {
                throw new IllegalArgumentException("Elemento nulo en arreglo");
            }
        }
        String prefijo = cadenas[0];
        for (int i = 1; i < cadenas.length; i++) {
            while (!cadenas[i].startsWith(prefijo)) {
                prefijo = prefijo.substring(0, prefijo.length() - 1);
                if (prefijo.isEmpty()) {
                    return "";
                }
            }
        }
        return prefijo;
    }

    public static String subcadenaComunMasLarga(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Cadenas nulas");
        }
        int n = a.length();
        int m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        int maxLen = 0;
        int endIdxA = 0;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (a.charAt(i - 1) == b.charAt(j - 1)) {
                    dp[i][j] = dp[i - 1][j - 1] + 1;
                    if (dp[i][j] > maxLen) {
                        maxLen = dp[i][j];
                        endIdxA = i;
                    }
                }
            }
        }
        return a.substring(endIdxA - maxLen, endIdxA);
    }
}
