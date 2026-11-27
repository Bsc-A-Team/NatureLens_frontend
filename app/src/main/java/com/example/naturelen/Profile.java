package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Profile extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_profile);

        View tvBack = findViewById(R.id.tvBack);
        View rowDiscoveries = findViewById(R.id.rowDiscoveries);
        View rowSaved = findViewById(R.id.rowSaved);
        View rowHelp = findViewById(R.id.rowHelp);
        View rowSettings = findViewById(R.id.rowSettings);

        tvBack.setOnClickListener(v -> finish());
        rowDiscoveries.setOnClickListener(v -> soon("My Discoveries"));
        rowSaved.setOnClickListener(v ->
                startActivity(new Intent(Profile.this, Saved.class)));
        rowHelp.setOnClickListener(v ->
                startActivity(new Intent(Profile.this, HelpCentre.class)));
        rowSettings.setOnClickListener(v ->
                startActivity(new Intent(Profile.this, AppSetting.class)));
    }

    private void soon(String name) {
        Toast.makeText(this, name + " coming soon", Toast.LENGTH_SHORT).show();
    }
}