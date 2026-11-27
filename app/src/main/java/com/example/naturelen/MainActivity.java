package com.example.naturelen;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etEmail, etPassword;
    Button btnSignIn;
    TextView tvSignUp, tvForgot;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnSignIn = findViewById(R.id.btnSignIn);
        tvSignUp = findViewById(R.id.tvSignUp);
        tvForgot = findViewById(R.id.tvForgot);

        btnSignIn.setOnClickListener(v -> {
            String email = etEmail.getText().toString().trim();
            String password = etPassword.getText().toString().trim();

            if (email.isEmpty() || password.isEmpty()) {
                Toast.makeText(this, "Please enter email and password", Toast.LENGTH_SHORT).show();
                return;
            }

            // NEW: admin login
            if (email.equalsIgnoreCase("admin@naturelen.com") && password.equals("admin123")) {
                startActivity(new Intent(MainActivity.this, AdminDashboard.class));
                finish();
                return;
            }
            // END NEW

            startActivity(new Intent(MainActivity.this, Home.class));
            finish();
        });

        tvSignUp.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, SignUp.class)));

        tvForgot.setOnClickListener(v ->
                startActivity(new Intent(MainActivity.this, ForgotPassword.class)));
    }
}