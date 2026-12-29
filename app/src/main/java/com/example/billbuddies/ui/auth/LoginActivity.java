package com.example.billbuddies.ui.auth;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billbuddies.MainActivity;
import com.example.billbuddies.R;
import com.example.billbuddies.data.AuthRepository;
import com.example.billbuddies.databinding.ActivityLoginBinding;
import com.example.billbuddies.util.Ui;

public class LoginActivity extends AppCompatActivity {

    private ActivityLoginBinding binding;
    private final AuthRepository authRepository = new AuthRepository();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityLoginBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.toolbar.setNavigationOnClickListener(v -> finish());
        binding.btnLogin.setOnClickListener(v -> login());
        binding.tvForgotPassword.setOnClickListener(v -> sendReset());
        binding.tvToRegister.setOnClickListener(v -> {
            startActivity(new Intent(this, RegisterActivity.class));
            finish();
        });
    }

    private void login() {
        String email = Ui.text(binding.etEmail);
        String password = String.valueOf(binding.etPassword.getText());
        if (email.isEmpty() || password.isEmpty()) {
            binding.etEmail.setError(getString(R.string.err_login_empty));
            return;
        }
        setLoading(true);
        authRepository.login(email, password, () -> Ui.restart(this, MainActivity.class), error -> {
            setLoading(false);
            Ui.toast(this, R.string.err_login_failed);
        });
    }

    // Firebase schickt die Mail
    private void sendReset() {
        String email = Ui.text(binding.etEmail);
        if (email.isEmpty()) {
            binding.etEmail.setError(getString(R.string.err_email_invalid));
            return;
        }
        authRepository.sendPasswordReset(email, () -> Ui.toast(this, R.string.msg_reset_sent), error -> Ui.error(this, error));
    }

    private void setLoading(boolean loading) {
        binding.progress.setVisibility(loading ? View.VISIBLE : View.GONE);
        binding.btnLogin.setEnabled(!loading);
    }
}
