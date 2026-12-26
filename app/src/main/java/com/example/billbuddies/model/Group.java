package com.example.billbuddies.model;

import com.google.firebase.Timestamp;
import com.google.firebase.firestore.DocumentId;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

// groups/{groupId}
public class Group {
    @DocumentId
    public String id;
    public String name;
    public String creatorUid;
    public List<String> memberUids = new ArrayList<>();
    // enthält auch ausgetretene Mitglieder
    public Map<String, String> memberNames = new HashMap<>();
    public Timestamp createdAt;

    public String nameOf(String uid) {
        String name = memberNames.get(uid);
        return name == null ? "?" : name;
    }
}
