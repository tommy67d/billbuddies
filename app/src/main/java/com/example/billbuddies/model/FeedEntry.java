package com.example.billbuddies.model;

import com.google.firebase.Timestamp;

// groups/{groupId}/feed/{id}
public class FeedEntry {
    public String type;
    public String text;
    public String actorUid;
    public String groupId;
    public String groupName;
    public Timestamp createdAt;
}
