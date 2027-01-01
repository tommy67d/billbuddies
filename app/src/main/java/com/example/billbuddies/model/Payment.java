package com.example.billbuddies.model;

import com.google.firebase.Timestamp;

public class Payment {
    public String fromUid;
    public String toUid;
    public long amountCents;
    public String createdByUid;
    public Timestamp createdAt;

    public Payment() {
    }

    public Payment(String fromUid, String toUid, long amountCents) {
        this.fromUid = fromUid;
        this.toUid = toUid;
        this.amountCents = amountCents;
    }
}