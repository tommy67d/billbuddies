package com.example.billbuddies.ui.expense;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;

import com.example.billbuddies.databinding.ActivityPlaceholderBinding;

// Platzhalter
public class AddExpenseActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        ActivityPlaceholderBinding binding = ActivityPlaceholderBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());
        binding.tvName.setText("AddExpenseActivity");
    }
}
