package com.example.billbuddies.data;

import com.example.billbuddies.model.User;
import com.example.billbuddies.util.Constants;
import com.google.firebase.Timestamp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.firestore.DocumentReference;
import com.google.firebase.firestore.FirebaseFirestore;

import java.util.Collections;
import java.util.Locale;
import java.util.function.Consumer;

// Registrieren, Login und Profil über Firebase
public class AuthRepository {

    private final FirebaseAuth auth = FirebaseAuth.getInstance();
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    // null, wenn niemand angemeldet ist
    public String currentUid() {
        return auth.getUid();
    }

    public static boolean isValidUsername(String username) {
        return username.toLowerCase(Locale.ROOT).matches(Constants.USERNAME_REGEX);
    }

    public void login(String email, String password, Runnable onDone, Consumer<String> onError) {
        auth.signInWithEmailAndPassword(email, password)
                .addOnSuccessListener(result -> onDone.run())
                .addOnFailureListener(e -> onError.accept(e.getMessage()));
    }

    public void register(String email, String username, String password, Runnable onDone, Consumer<String> onError) {
        DocumentReference nameRef = db.collection(Constants.COL_USERNAMES).document(username.toLowerCase(Locale.ROOT));
        // erst prüfen, ob der Name frei ist
        nameRef.get().addOnSuccessListener(nameDoc -> {
            if (nameDoc.exists()) {
                onError.accept(Constants.ERR_USERNAME_TAKEN);
                return;
            }
            auth.createUserWithEmailAndPassword(email, password).addOnSuccessListener(result -> {
                FirebaseUser firebaseUser = result.getUser();
                User user = new User();
                user.uid = firebaseUser.getUid();
                user.username = username;
                user.usernameLower = nameRef.getId();
                user.displayName = username;
                user.email = email;
                user.createdAt = Timestamp.now();
                // Profil und Username zusammen speichern
                db.batch()
                        .set(db.collection(Constants.COL_USERS).document(user.uid), user)
                        .set(nameRef, Collections.singletonMap(Constants.F_UID, user.uid))
                        .commit()
                        .addOnSuccessListener(unused -> onDone.run())
                        // kein Konto ohne Profil übrig lassen
                        .addOnFailureListener(e -> firebaseUser.delete()
                                .addOnCompleteListener(task -> onError.accept(Constants.ERR_USERNAME_TAKEN)));
            }).addOnFailureListener(e -> onError.accept(e.getMessage()));
        }).addOnFailureListener(e -> onError.accept(e.getMessage()));
    }

    public void sendPasswordReset(String email, Runnable onDone, Consumer<String> onError) {
        auth.sendPasswordResetEmail(email)
                .addOnSuccessListener(unused -> onDone.run())
                .addOnFailureListener(e -> onError.accept(e.getMessage()));
    }

    public void loadMyUser(Consumer<User> onResult, Consumer<String> onError) {
        db.collection(Constants.COL_USERS).document(currentUid()).get()
                .addOnSuccessListener(doc -> onResult.accept(doc.toObject(User.class)))
                .addOnFailureListener(e -> onError.accept(e.getMessage()));
    }

    public void logout() {
        auth.signOut();
    }
}
