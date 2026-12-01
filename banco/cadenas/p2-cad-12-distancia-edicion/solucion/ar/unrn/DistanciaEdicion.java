package ar.unrn;

public class DistanciaEdicion {
    public static int distanciaHamming(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Cadenas nulas");
        }
        if (a.length() != b.length()) {
            throw new IllegalArgumentException("Las cadenas deben tener igual longitud");
        }
        int dist = 0;
        for (int i = 0; i < a.length(); i++) {
            if (a.charAt(i) != b.charAt(i)) {
                dist++;
            }
        }
        return dist;
    }

    public static int distanciaLevenshtein(String a, String b) {
        if (a == null || b == null) {
            throw new IllegalArgumentException("Cadenas nulas");
        }
        int n = a.length();
        int m = b.length();
        int[][] dp = new int[n + 1][m + 1];
        for (int i = 0; i <= n; i++) dp[i][0] = i;
        for (int j = 0; j <= m; j++) dp[0][j] = j;

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                int costo = (a.charAt(i - 1) == b.charAt(j - 1)) ? 0 : 1;
                dp[i][j] = Math.min(
                    Math.min(dp[i - 1][j] + 1, dp[i][j - 1] + 1),
                    dp[i - 1][j - 1] + costo
                );
            }
        }
        return dp[n][m];
    }
}
