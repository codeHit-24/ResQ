package com.example.resq;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class TrackingActivity extends AppCompatActivity {

    TextView navSOS, navNearby, navContacts, navTracking;
        Button btn5min, btn10min, btn15min, btn30min, btnStartTracking;
        boolean isTracking = false;

    @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.tracking);

            // Interval buttons
            btn5min = findViewById(R.id.btn5min);
            btn10min = findViewById(R.id.btn10min);
            btn15min = findViewById(R.id.btn15min);
            btn30min = findViewById(R.id.btn30min);
            btnStartTracking = findViewById(R.id.btnStartTracking);

            Button[] intervalButtons = {btn5min, btn10min, btn15min, btn30min};

            View.OnClickListener intervalClickListener = v -> {
                // Reset all buttons to gray
                for (Button b : intervalButtons) {
                    b.setBackgroundTintList(
                            ContextCompat.getColorStateList(this, R.color.dark_btn)
                    );
                }

                // Set clicked button to red
                ((Button) v).setBackgroundTintList(
                        ContextCompat.getColorStateList(this, R.color.red_btn)
                );
            };

            btn5min.setOnClickListener(intervalClickListener);
            btn10min.setOnClickListener(intervalClickListener);
            btn15min.setOnClickListener(intervalClickListener);
            btn30min.setOnClickListener(intervalClickListener);

        btnStartTracking.setOnClickListener(v -> {
            if (!isTracking) {
                // Start tracking
                isTracking = true;
                btnStartTracking.setText("⏹ Stop Tracking");
                btnStartTracking.setBackgroundTintList(
                        ContextCompat.getColorStateList(this, R.color.red_btn)
                );

                Toast.makeText(this, "Live Tracking Started", Toast.LENGTH_SHORT).show();

            } else {
                // Stop tracking
                isTracking = false;
                btnStartTracking.setText("▶ Start Live Tracking");
                btnStartTracking.setBackgroundTintList(
                        ContextCompat.getColorStateList(this, R.color.green_btn)
                );

                Toast.makeText(this, "Live Tracking Stopped", Toast.LENGTH_SHORT).show();
            }
        });


        // Bottom navigation
            navSOS = findViewById(R.id.navSOS);
            navNearby = findViewById(R.id.navNearby);
            navContacts = findViewById(R.id.navContacts);
            navTracking = findViewById(R.id.navTracking);

            navSOS.setOnClickListener(v ->
                    startActivity(new Intent(this, MainActivity.class)));

            navNearby.setOnClickListener(v ->
                    startActivity(new Intent(this, NearbyActivity.class)));

            navContacts.setOnClickListener(v ->
                    startActivity(new Intent(this, ContactsActivity.class)));
        }
    }

