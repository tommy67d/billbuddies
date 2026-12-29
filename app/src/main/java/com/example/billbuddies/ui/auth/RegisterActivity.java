package com.example.billbuddies.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.util.Patterns;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billbuddies.MainActivity;
import com.example.billbuddies.R;
import com.example.billbuddies.data.AuthRepository;
import com.example.billbuddies.databinding.ActivityRegisterBinding;
import com.example.billbuddies.util.Constants;
import com.example.billbuddies.util.Ui;

public class RegisterActivity extends AppCompatActivity {

    private ActivityRegisterBinding binding;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityRegisterBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.toolbar.setNavigationOnClickListener(v -> finish());
        binding.btnRegister.setOnClickListener(v -> register());
        binding.tvToLogin.setOnClickListener(v -> {
            startActivity(new Intent(this, LoginActivity.class));
            finish();
        });
    }

    private void register() {
        String email = Ui.text(binding.etEmail);
        String username = Ui.text(binding.etUsername);
        String password = String.valueOf(binding.etPassword.getText());
        // Fehler direkt am Feld anzeigen
        if (!Patterns.EMAIL_ADDRESS.matcher(email).matches()) {
            binding.etEmail.setError(getString(R.string.err_email_invalid));
        } else if (!AuthRepository.isValidUsername(username)) {
            binding.etUsername.setError(getString(R.string.err_username_invalid));
        } else if (password.length() < 6) {
            binding.etPassword.setError(getString(R.string.err_password_short));
        } else if (!password.equals(String.valueOf(binding.etPasswordRepeat.getText()))) {
            binding.etPasswordRepeat.setError(getString(R.string.err_password_mismatch));
        } else {
            binding.progress.setVisibility(View.VISIBLE);
            binding.btnRegister.setEnabled(false);
            new AuthRepository().register(email, username, password, () -> Ui.restart(this, MainActivity.class), error -> {
                binding.progress.setVisibility(View.GONE);
                binding.btnRegister.setEnabled(true);
                if (Constants.ERR_USERNAME_TAKEN.equals(error)) {
                    Ui.toast(this, R.string.err_username_taken);
                } else {
                    Ui.error(this, error);
                }
            });
        }
    }
}
