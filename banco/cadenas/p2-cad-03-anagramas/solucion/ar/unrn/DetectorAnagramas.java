package ar.unrn;

import java.util.Arrays;
import java.util.Locale;

public class DetectorAnagramas {
    public static boolean sonAnagramas(String a, String b) {
        if (a == null || b == null) {
            return false;
        }
        String ca = a.replaceAll("\\s+", "").toLowerCase(Locale.ROOT);
        String cb = b.replaceAll("\\s+", "").toLowerCase(Locale.ROOT);
        if (ca.isEmpty() || cb.isEmpty() || ca.length() != cb.length()) {
            return false;
        }
        char[] arrA = ca.toCharArray();
        char[] arrB = cb.toCharArray();
        Arrays.sort(arrA);
        Arrays.sort(arrB);
        return Arrays.equals(arrA, arrB);
    }
}
