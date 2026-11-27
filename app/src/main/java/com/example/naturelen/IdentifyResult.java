package com.example.naturelen;

import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class IdentifyResult extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_identify_result);

        ImageView ivResult = findViewById(R.id.ivResult);
        TextView tvName = findViewById(R.id.tvName);
        TextView tvScientific = findViewById(R.id.tvScientific);
        TextView tvChip1 = findViewById(R.id.tvChip1);
        TextView tvChip2 = findViewById(R.id.tvChip2);
        TextView tvChip3 = findViewById(R.id.tvChip3);
        TextView tvDetails = findViewById(R.id.tvDetails);
        View tvBack = findViewById(R.id.tvBack);
        View btnAnother = findViewById(R.id.btnAnother);

        // The photo sent from the previous screen
        Uri photo = getIntent().getData();
        if (photo != null) {
            ivResult.setImageURI(photo);
        }

        // Sample result (real identification will replace this later)
        tvName.setText("Hibiscus");
        tvScientific.setText("Hibiscus rosa-sinensis");
        tvChip1.setText("🌺 Flower");
        tvChip2.setText("☀ Full sun");
        tvChip3.setText("💧 Regular water");
        tvDetails.setText("Hibiscus is a tropical shrub known for its large, bright, "
                + "trumpet-shaped flowers. It grows best in warm climates with plenty "
                + "of sunlight and regular watering. The flowers are often used in "
                + "teas and traditional remedies.");

        tvBack.setOnClickListener(v -> finish());
        btnAnother.setOnClickListener(v -> finish());
    }
}