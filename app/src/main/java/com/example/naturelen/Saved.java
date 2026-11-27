package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class Saved extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_saved);

        // Bottom nav
        findViewById(R.id.navHome).setOnClickListener(v ->
                startActivity(new Intent(Saved.this, Home.class)));
        findViewById(R.id.navExplore).setOnClickListener(v ->
                startActivity(new Intent(Saved.this, Explore.class)));
        findViewById(R.id.navProfile).setOnClickListener(v ->
                startActivity(new Intent(Saved.this, Profile.class)));

        // Remove buttons (hide the row)
        hideOnTap(R.id.remove1, R.id.saved1);
        hideOnTap(R.id.remove2, R.id.saved2);
        hideOnTap(R.id.remove3, R.id.saved3);
    }

    private void hideOnTap(int buttonId, int rowId) {
        findViewById(buttonId).setOnClickListener(v -> {
            findViewById(rowId).setVisibility(View.GONE);
            Toast.makeText(Saved.this, "Removed from Saved", Toast.LENGTH_SHORT).show();
        });
    }
}