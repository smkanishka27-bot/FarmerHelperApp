package com.example.farmerhelperapp;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class GuidanceActivity extends AppCompatActivity {

    private static final String EXPERT_PHONE = "9876543210";
    private static final String EXPERT_EMAIL = "agri.expert@example.com";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Crop Guidance");
        setContentView(R.layout.activity_guidance);

        TextView tvGuidance = findViewById(R.id.tvGuidance);
        Button btnCall = findViewById(R.id.btnCall);
        Button btnSms = findViewById(R.id.btnSms);
        Button btnEmail = findViewById(R.id.btnEmail);

        Intent i = getIntent();
        String crop = i.getStringExtra("crop");
        String soil = i.getStringExtra("soil");
        String season = i.getStringExtra("season");

        String tips = generateTips(crop, soil, season);

        String result =
                "Selected Crop: " + crop + "\n" +
                        "Soil Type: " + soil + "\n" +
                        "Season: " + season + "\n\n" +
                        "Guidance:\n" + tips;

        tvGuidance.setText(result);

        btnCall.setOnClickListener(v -> showConfirmDialog(
                "Call Expert",
                "Do you want to call the agriculture expert?",
                this::callExpert
        ));

        btnSms.setOnClickListener(v -> showConfirmDialog(
                "Send SMS",
                "Do you want to send SMS to the expert?",
                this::smsExpert
        ));

        btnEmail.setOnClickListener(v -> emailExpert());
    }

    private String generateTips(String crop, String soil, String season) {
        StringBuilder sb = new StringBuilder();

        // Basic season advice
        if ("Monsoon".equalsIgnoreCase(season)) {
            sb.append("• Ensure proper drainage to avoid waterlogging.\n");
            sb.append("• Use disease-resistant seeds.\n");
        } else if ("Summer".equalsIgnoreCase(season)) {
            sb.append("• Water the crop regularly (morning/evening).\n");
            sb.append("• Use mulching to reduce water loss.\n");
        } else {
            sb.append("• Provide balanced fertilizers.\n");
            sb.append("• Avoid over-watering during cold season.\n");
        }

        // Soil advice
        if (soil.toLowerCase().contains("sandy")) {
            sb.append("• Sandy soil needs more frequent watering.\n");
            sb.append("• Add compost to improve water holding.\n");
        } else if (soil.toLowerCase().contains("clay")) {
            sb.append("• Clay soil retains water; avoid over irrigation.\n");
            sb.append("• Mix organic matter for better aeration.\n");
        } else if (soil.toLowerCase().contains("loamy")) {
            sb.append("• Loamy soil is ideal; maintain moisture.\n");
        } else {
            sb.append("• Add organic manure to improve soil fertility.\n");
        }

        // Crop specific
        if ("Rice".equalsIgnoreCase(crop)) {
            sb.append("• Rice prefers good water availability and nutrients.\n");
        } else if ("Cotton".equalsIgnoreCase(crop)) {
            sb.append("• Cotton needs proper pest control and moderate irrigation.\n");
        } else if ("Banana".equalsIgnoreCase(crop)) {
            sb.append("• Banana needs regular watering and potassium-rich fertilizer.\n");
        } else {
            sb.append("• Monitor pests and follow proper spacing between plants.\n");
        }

        sb.append("\nNeed help? Contact expert using buttons below.");
        return sb.toString();
    }

    private void showConfirmDialog(String title, String message, Runnable onYes) {
        new AlertDialog.Builder(this)
                .setTitle(title)
                .setMessage(message)
                .setPositiveButton("Yes", (d, w) -> onYes.run())
                .setNegativeButton("No", (d, w) -> d.dismiss())
                .show();
    }

    private void callExpert() {
        Intent dial = new Intent(Intent.ACTION_DIAL);
        dial.setData(Uri.parse("tel:" + EXPERT_PHONE));
        startActivity(dial);
    }

    private void smsExpert() {
        Intent sms = new Intent(Intent.ACTION_SENDTO);
        sms.setData(Uri.parse("smsto:" + EXPERT_PHONE));
        sms.putExtra("sms_body", "Hello Expert, I need help with crop guidance.");
        startActivity(sms);
    }

    private void emailExpert() {
        Intent email = new Intent(Intent.ACTION_SENDTO);
        email.setData(Uri.parse("mailto:" + EXPERT_EMAIL));
        email.putExtra(Intent.EXTRA_SUBJECT, "Crop Guidance Help");
        email.putExtra(Intent.EXTRA_TEXT, "Hello Expert,\nI need guidance for my crop.\nThank you.");
        startActivity(Intent.createChooser(email, "Choose Email App"));
    }
}