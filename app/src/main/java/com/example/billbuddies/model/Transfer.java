package com.example.billbuddies.model;

public class Transfer {
    public final String fromUid;
    public final String toUid;
    public final long amountCents;

    public Transfer(String fromUid, String toUid, long amountCents) {
        this.fromUid = fromUid;
        this.toUid = toUid;
        this.amountCents = amountCents;
    }
}
