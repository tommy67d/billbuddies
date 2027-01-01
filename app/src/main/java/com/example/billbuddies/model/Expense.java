package com.example.billbuddies.model;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;

import java.util.HashMap;
import java.util.Map;

public class Expense {
    @DocumentId
    public String id;
    public String title;
    public long amountCents;
    public String paidByUid;
    public Map<String, Long> shares = new HashMap<>();
    public String splitType;
    public String category;
    public Timestamp date;
    public String createdByUid;
    public Timestamp createdAt;
}
