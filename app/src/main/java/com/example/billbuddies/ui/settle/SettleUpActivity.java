package com.example.billbuddies.ui.settle;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billbuddies.databinding.ActivityPlaceholderBinding;

// Platzhalter
public class SettleUpActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPlaceholderBinding binding = ActivityPlaceholderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.tvName.setText("SettleUpActivity");
    }
}
