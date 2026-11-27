package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Home extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        View btnTakePhoto = findViewById(R.id.btnTakePhoto);
        View btnGallery = findViewById(R.id.btnGallery);
        View tvProfile = findViewById(R.id.tvProfile);
        View cardPlants = findViewById(R.id.cardPlants);
        View cardAnimals = findViewById(R.id.cardAnimals);
        View navExplore = findViewById(R.id.navExplore);
        View navSaved = findViewById(R.id.navSaved);
        View navProfile = findViewById(R.id.navProfile);

        btnTakePhoto.setOnClickListener(v -> openIdentify("camera"));
        btnGallery.setOnClickListener(v -> openIdentify("gallery"));

        tvProfile.setOnClickListener(v -> openProfile());
        navProfile.setOnClickListener(v -> openProfile());

        cardPlants.setOnClickListener(v -> soon("Plants"));
        cardAnimals.setOnClickListener(v -> soon("Animals"));
        navExplore.setOnClickListener(v -> openExplore());
        navSaved.setOnClickListener(v -> openSaved());
    }

    private void openIdentify(String mode) {
        Intent intent = new Intent(Home.this, FlowerIdentify.class);
        intent.putExtra("mode", mode);
        startActivity(intent);
    }

    private void openProfile() {
        startActivity(new Intent(Home.this, Profile.class));
    }

    private void openExplore() {
        startActivity(new Intent(Home.this, Explore.class));
    }

    private void openSaved() {
        startActivity(new Intent(Home.this, Saved.class));
    }

    private void soon(String name) {
        Toast.makeText(this, name + " coming soon", Toast.LENGTH_SHORT).show();
    }
}