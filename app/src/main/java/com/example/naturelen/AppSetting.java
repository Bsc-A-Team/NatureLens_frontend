package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class AppSetting extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_app_setting);

        View tvBack = findViewById(R.id.tvBack);
        View rowLanguage = findViewById(R.id.rowLanguage);
        View rowAbout = findViewById(R.id.rowAbout);
        View btnLogout = findViewById(R.id.btnLogout);

        tvBack.setOnClickListener(v -> finish());
        rowLanguage.setOnClickListener(v -> soon("Language"));
        rowAbout.setOnClickListener(v -> soon("About"));

        btnLogout.setOnClickListener(v ->
                new AlertDialog.Builder(AppSetting.this)
                        .setTitle("Log out")
                        .setMessage("Are you sure you want to log out?")
                        .setPositiveButton("Log out", (dialog, which) -> {
                            Intent intent = new Intent(AppSetting.this, MainActivity.class);
                            intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
                            startActivity(intent);
                        })
                        .setNegativeButton("Cancel", null)
                        .show());
    }

    private void soon(String name) {
        Toast.makeText(this, name + " coming soon", Toast.LENGTH_SHORT).show();
    }
}