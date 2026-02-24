package com.example.farmerhelperapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private Spinner spCrop, spSoil, spSeason;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setTitle("Farmer Helper - REGNO"); // optional
        setContentView(R.layout.activity_main);

        spCrop = findViewById(R.id.spCrop);
        spSoil = findViewById(R.id.spSoil);
        spSeason = findViewById(R.id.spSeason);
        Button btnGuide = findViewById(R.id.btnGuide);

        // Crop spinner
        ArrayAdapter<CharSequence> cropAdapter = ArrayAdapter.createFromResource(
                this, R.array.crop_types, android.R.layout.simple_spinner_item
        );
        cropAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spCrop.setAdapter(cropAdapter);

        // Soil spinner
        ArrayAdapter<CharSequence> soilAdapter = ArrayAdapter.createFromResource(
                this, R.array.soil_types, android.R.layout.simple_spinner_item
        );
        soilAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSoil.setAdapter(soilAdapter);

        // Season spinner
        ArrayAdapter<CharSequence> seasonAdapter = ArrayAdapter.createFromResource(
                this, R.array.seasons, android.R.layout.simple_spinner_item
        );
        seasonAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spSeason.setAdapter(seasonAdapter);

        btnGuide.setOnClickListener(v -> openGuidance());
    }

    private void openGuidance() {
        String crop = spCrop.getSelectedItem().toString();
        String soil = spSoil.getSelectedItem().toString();
        String season = spSeason.getSelectedItem().toString();

        Intent i = new Intent(MainActivity.this, GuidanceActivity.class);
        i.putExtra("crop", crop);
        i.putExtra("soil", soil);
        i.putExtra("season", season);
        startActivity(i);
    }
}