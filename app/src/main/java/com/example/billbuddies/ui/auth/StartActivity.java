package com.example.billbuddies.ui.auth;

import android.content.Intent;
import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billbuddies.MainActivity;
import com.example.billbuddies.data.AuthRepository;
import com.example.billbuddies.databinding.ActivityStartBinding;

public class StartActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // schon angemeldet: direkt weiter
        if (new AuthRepository().currentUid() != null) {
            startActivity(new Intent(this, MainActivity.class));
            finish();
            return;
        }
        ActivityStartBinding binding = ActivityStartBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.btnRegister.setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        binding.btnLogin.setOnClickListener(v -> startActivity(new Intent(this, LoginActivity.class)));
    }
}
