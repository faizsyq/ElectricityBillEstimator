package com.example.electricitybillestimator;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class AboutActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_about);

        // Find the GitHub text element in the XML
        TextView tvGithub = findViewById(R.id.tvGithub);

        // Listen for when the user taps on the GitHub text
        tvGithub.setOnClickListener(v -> {

            // IMPORTANT: Replace this with the actual URL to your assignment repository
            String url = "https://github.com/faizsyq/ElectricityBillEstimator";

            // Create an Implicit Intent. ACTION_VIEW tells Android we want to view something.
            Intent intent = new Intent(Intent.ACTION_VIEW);

            // Give the Intent the web address we want to open
            intent.setData(Uri.parse(url));

            // Launch the intent (This will open Chrome or the device's default web browser)
            startActivity(intent);
        });
    }
}