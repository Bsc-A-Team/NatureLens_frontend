package com.example.naturelen;

import android.content.ActivityNotFoundException;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;
import java.util.List;

public class HelpCentre extends AppCompatActivity {

    // Sample FAQ text: edit these as you like
    private final String[] questions = {
            "How does flower identification work?",
            "Why is my photo not being identified?",
            "How do I reset my password?",
            "How do I log out?",
            "How do I report a wrong result?"
    };

    private final String[] answers = {
            "Take a photo or choose one from your gallery, then tap Identify to see the name and details.",
            "Try a clear, well-lit photo with the flower or animal in the centre. Avoid blurry or very dark pictures.",
            "On the login screen tap Forgot password, enter your email and follow the steps.",
            "Open Profile, tap Settings, then tap Log out.",
            "Use the message form below and tell us which result was wrong."
    };

    private final List<View> faqItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_help_centre);

        findViewById(R.id.tvBack).setOnClickListener(v -> finish());

        setupContact();
        setupFaq();
        setupSearch();
        setupMessageForm();
    }

    // Chat, call and email cards
    private void setupContact() {
        findViewById(R.id.cardChat).setOnClickListener(v ->
                toast("Live chat coming soon"));

        findViewById(R.id.cardCall).setOnClickListener(v ->
                open(new Intent(Intent.ACTION_DIAL, Uri.parse("tel:+910000000000"))));

        findViewById(R.id.cardEmail).setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_SENDTO, Uri.parse("mailto:support@naturelen.com"));
            intent.putExtra(Intent.EXTRA_SUBJECT, "Naturelen support");
            open(intent);
        });
    }

    // FAQ cards that expand when tapped
    private void setupFaq() {
        LinearLayout container = findViewById(R.id.faqContainer);
        LayoutInflater inflater = LayoutInflater.from(this);

        for (int i = 0; i < questions.length; i++) {
            View item = inflater.inflate(R.layout.item_faq, container, false);
            TextView tvQuestion = item.findViewById(R.id.tvQuestion);
            TextView tvAnswer = item.findViewById(R.id.tvAnswer);
            TextView tvArrow = item.findViewById(R.id.tvArrow);

            tvQuestion.setText(questions[i]);
            tvAnswer.setText(answers[i]);

            item.setOnClickListener(v -> {
                boolean open = tvAnswer.getVisibility() == View.VISIBLE;
                tvAnswer.setVisibility(open ? View.GONE : View.VISIBLE);
                tvArrow.setText(open ? "+" : "−");
            });

            container.addView(item);
            faqItems.add(item);
        }
    }

    // Search box filters the FAQ list
    private void setupSearch() {
        EditText etSearch = findViewById(R.id.etSearch);
        etSearch.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) { }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                String text = s.toString().trim().toLowerCase();
                for (int i = 0; i < faqItems.size(); i++) {
                    boolean match = questions[i].toLowerCase().contains(text)
                            || answers[i].toLowerCase().contains(text);
                    faqItems.get(i).setVisibility(match ? View.VISIBLE : View.GONE);
                }
            }

            @Override
            public void afterTextChanged(Editable s) { }
        });
    }

    // Message form (checks the fields only, nothing is sent yet)
    private void setupMessageForm() {
        EditText etSubject = findViewById(R.id.etSubject);
        EditText etMessage = findViewById(R.id.etMessage);

        findViewById(R.id.btnSend).setOnClickListener(v -> {
            String subject = etSubject.getText().toString().trim();
            String message = etMessage.getText().toString().trim();

            if (subject.isEmpty() || message.isEmpty()) {
                toast("Please fill in the subject and message");
            } else {
                toast("Thanks! We'll get back to you soon.");
                etSubject.setText("");
                etMessage.setText("");
            }
        });
    }

    private void open(Intent intent) {
        try {
            startActivity(intent);
        } catch (ActivityNotFoundException e) {
            toast("No app found to open this");
        }
    }

    private void toast(String message) {
        Toast.makeText(this, message, Toast.LENGTH_SHORT).show();
    }
}