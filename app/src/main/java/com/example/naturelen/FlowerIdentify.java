package com.example.naturelen;

import android.content.Intent;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;

public class FlowerIdentify extends AppCompatActivity {

    ImageView ivPreview;
    Uri photoUri = null;

    ActivityResultLauncher<Void> cameraLauncher = registerForActivityResult(
            new ActivityResultContracts.TakePicturePreview(),
            (Bitmap photo) -> {
                if (photo != null) {
                    ivPreview.setImageBitmap(photo);
                    photoUri = saveBitmap(photo);
                }
            });

    ActivityResultLauncher<String> galleryLauncher = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            (Uri uri) -> {
                if (uri != null) {
                    ivPreview.setImageURI(uri);
                    photoUri = uri;
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_flower_identify);

        ivPreview = findViewById(R.id.ivPreview);
        View tvBack = findViewById(R.id.tvBack);
        View btnCamera = findViewById(R.id.btnCamera);
        View btnChoose = findViewById(R.id.btnChoose);
        View btnIdentify = findViewById(R.id.btnIdentify);

        tvBack.setOnClickListener(v -> finish());
        btnCamera.setOnClickListener(v -> cameraLauncher.launch(null));
        btnChoose.setOnClickListener(v -> galleryLauncher.launch("image/*"));

        btnIdentify.setOnClickListener(v -> {
            if (photoUri == null) {
                Toast.makeText(this, "Please take or choose a photo first", Toast.LENGTH_SHORT).show();
            } else {
                Intent intent = new Intent(FlowerIdentify.this, IdentifyResult.class);
                intent.setData(photoUri);
                intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
                startActivity(intent);
            }
        });

        if (savedInstanceState == null) {
            String mode = getIntent().getStringExtra("mode");
            if ("camera".equals(mode)) {
                cameraLauncher.launch(null);
            } else if ("gallery".equals(mode)) {
                galleryLauncher.launch("image/*");
            }
        }
    }

    private Uri saveBitmap(Bitmap bmp) {
        File file = new File(getCacheDir(), "photo.jpg");
        try (FileOutputStream out = new FileOutputStream(file)) {
            bmp.compress(Bitmap.CompressFormat.JPEG, 90, out);
            return Uri.fromFile(file);
        } catch (IOException e) {
            return null;
        }
    }
}