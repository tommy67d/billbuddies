package com.example.billbuddies.data;

import com.example.billbuddies.model.FeedEntry;
import com.example.billbuddies.util.Constants;
import com.google.android.gms.tasks.Task;
import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.firestore.CollectionReference;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

public class FeedRepository {

    private CollectionReference feed(String groupId) {
        return FirebaseFirestore.getInstance().collection(Constants.COL_GROUPS).document(groupId)
                .collection(Constants.COL_FEED);
    }

    // speichert einen Eintrag im Feed
    public Task<DocumentReference> log(String groupId, String groupName, String type, String text) {
        FeedEntry entry = new FeedEntry();
        entry.type = type;
        entry.text = text;
        entry.actorUid = FirebaseAuth.getInstance().getUid();
        entry.groupId = groupId;
        entry.groupName = groupName;
        entry.createdAt = Timestamp.now();
        return feed(groupId).add(entry);
    }
}
