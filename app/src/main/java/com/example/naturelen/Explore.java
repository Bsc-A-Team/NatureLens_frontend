package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Explore extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_explore);

        // Bottom nav
        findViewById(R.id.navHome).setOnClickListener(v ->
                startActivity(new Intent(Explore.this, Home.class)));
        findViewById(R.id.navSaved).setOnClickListener(v ->
                startActivity(new Intent(Explore.this, Saved.class)));
        findViewById(R.id.navProfile).setOnClickListener(v ->
                startActivity(new Intent(Explore.this, Profile.class)));

        // Cards
        int[] cards = {R.id.card1, R.id.card2, R.id.card3, R.id.card4};
        for (int id : cards) {
            View card = findViewById(id);
            card.setOnClickListener(v ->
                    Toast.makeText(Explore.this, "Details coming soon", Toast.LENGTH_SHORT).show());
        }
    }
}