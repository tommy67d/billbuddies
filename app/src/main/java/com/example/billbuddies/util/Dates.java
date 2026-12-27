package com.example.billbuddies.util;

import com.google.firebase.Timestamp;

import java.text.SimpleDateFormat;
import java.util.Locale;

public final class Dates {
    private Dates() {
    }

    public static String format(Timestamp timestamp, boolean withTime) {
        return timestamp == null ? "" : new SimpleDateFormat(withTime ? "dd.MM.yyyy HH:mm" : "dd.MM.yyyy",
                Locale.GERMANY).format(timestamp.toDate());
    }

    // zum Sortieren
    public static long millis(Timestamp timestamp) {
        return timestamp == null ? 0L : timestamp.toDate().getTime();
    }
}
