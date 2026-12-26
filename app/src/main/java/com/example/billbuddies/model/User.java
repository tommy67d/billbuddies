package com.example.billbuddies.model;

import com.google.firebase.Timestamp;

// users/{uid}
public class User {
    public String uid;
    public String username;
    public String usernameLower;
    public String displayName;
    public String email;
    public Timestamp createdAt;
}
