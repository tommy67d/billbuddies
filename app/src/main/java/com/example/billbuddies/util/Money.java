package com.example.billbuddies.util;

import java.math.BigDecimal;
import java.text.DecimalFormat;
import java.text.DecimalFormatSymbols;
import java.util.Locale;

// Beträge immer in Cent
public final class Money {
    private Money() {
    }

    // null bei ungültiger Eingabe
    public static Long parseToCents(String input) {
        try {
            BigDecimal value = new BigDecimal(input.trim().replace(',', '.'));
            return value.scale() > 2 ? null : value.movePointRight(2).longValueExact();
        } catch (RuntimeException e) {
            return null;
        }
    }

    public static String format(long cents) {
        return withPattern("#,##0.00", cents) + " €";
    }

    // ohne Tausenderpunkt und €
    public static String formatPlain(long cents) {
        return withPattern("0.00", cents);
    }

    private static String withPattern(String pattern, long cents) {
        return new DecimalFormat(pattern, DecimalFormatSymbols.getInstance(Locale.GERMANY))
                .format(BigDecimal.valueOf(cents, 2));
    }
}
