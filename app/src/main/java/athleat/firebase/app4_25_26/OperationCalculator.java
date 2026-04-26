package athleat.firebase.app4_25_26;

import java.math.BigInteger;

public final class OperationCalculator {

    private static final int MAX_DIGITS = 5;

    private OperationCalculator() {
    }

    public static boolean isValidSignedFiveDigitNumber(String value) {
        return value != null && value.matches("^-?\\d{1," + MAX_DIGITS + "}$");
    }

    public static String formatDouble(double value) {
        if (Math.abs(value - Math.rint(value)) < 1e-9) {
            return String.valueOf((long) Math.rint(value));
        }
        return String.format(java.util.Locale.US, "%.6f", value).replaceAll("0+$", "").replaceAll("\\.$", "");
    }

    public static BigInteger combinations(int n, int r) {
        if (n < 0 || r < 0 || r > n) {
            throw new IllegalArgumentException("Per combinacions: n i r han de ser >= 0 i n >= r.");
        }

        int k = Math.min(r, n - r);
        BigInteger result = BigInteger.ONE;

        // Formula multiplicativa per evitar factorials molt grans.
        for (int i = 1; i <= k; i++) {
            result = result.multiply(BigInteger.valueOf(n - k + i));
            result = result.divide(BigInteger.valueOf(i));
        }

        return result;
    }
}

