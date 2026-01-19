package com.example.resq;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class NearbyActivity extends AppCompatActivity {

    // Bottom navigation
    TextView navSOS, navNearby, navContacts, navTracking;

    // Filter buttons
    Button btnAll, btnHospital, btnPolice, btnShelter;

    // Service cards
    LinearLayout hospitalCard, policeCard, shelterCard;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.nearby);

        // Edge-to-edge safe area
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.nearbyRoot), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        // FIND VIEWS
        navSOS = findViewById(R.id.navSOS);
        navNearby = findViewById(R.id.navNearby);
        navContacts = findViewById(R.id.navContacts);
        navTracking = findViewById(R.id.navTracking);

        btnAll = findViewById(R.id.btnAll);
        btnHospital = findViewById(R.id.btnHospital);
        btnPolice = findViewById(R.id.btnPolice);
        btnShelter = findViewById(R.id.btnShelter);

        // Service card
        hospitalCard = (LinearLayout) findViewById(R.id.btnNavigateHospital).getParent().getParent();
        policeCard = (LinearLayout) findViewById(R.id.btnNavigatePolice).getParent().getParent();
        shelterCard = (LinearLayout) findViewById(R.id.btnNavigateShelter).getParent().getParent();

        // FILTER LOGIC
        btnAll.setOnClickListener(v -> {
            selectButton(btnAll);
            hospitalCard.setVisibility(View.VISIBLE);
            policeCard.setVisibility(View.VISIBLE);
            shelterCard.setVisibility(View.VISIBLE);
        });

        btnHospital.setOnClickListener(v -> {
            selectButton(btnHospital);
            hospitalCard.setVisibility(View.VISIBLE);
            policeCard.setVisibility(View.GONE);
            shelterCard.setVisibility(View.GONE);
        });

        btnPolice.setOnClickListener(v -> {
            selectButton(btnPolice);
            hospitalCard.setVisibility(View.GONE);
            policeCard.setVisibility(View.VISIBLE);
            shelterCard.setVisibility(View.GONE);
        });

        btnShelter.setOnClickListener(v -> {
            selectButton(btnShelter);
            hospitalCard.setVisibility(View.GONE);
            policeCard.setVisibility(View.GONE);
            shelterCard.setVisibility(View.VISIBLE);
        });

        // SERVICE BUTTON ACTIONS
        findViewById(R.id.btnNavigateHospital)
                .setOnClickListener(v -> toast("Opening Hospital in Maps"));

        findViewById(R.id.btnCallHospital)
                .setOnClickListener(v -> toast("Calling Hospital"));

        findViewById(R.id.btnNavigatePolice)
                .setOnClickListener(v -> toast("Opening Police Station in Maps"));

        findViewById(R.id.btnCallPolice)
                .setOnClickListener(v -> toast("Calling Police Station"));

        findViewById(R.id.btnNavigateShelter)
                .setOnClickListener(v -> toast("Opening Shelter in Maps"));

        findViewById(R.id.btnCallShelter)
                .setOnClickListener(v -> toast("Calling Shelter"));

        //
        // .+
        // BOTTOM NAVIGATION
        navSOS.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        navContacts.setOnClickListener(v ->
                startActivity(new Intent(this, ContactsActivity.class)));

        navTracking.setOnClickListener(v ->
                startActivity(new Intent(this, TrackingActivity.class)));
    }

    // HELPER METHODS
    private void selectButton(Button selected) {
        resetButtons();
        selected.setBackgroundTintList(
                android.content.res.ColorStateList.valueOf(
                        android.graphics.Color.parseColor("#E53935")
                )
        );
    }

    private void resetButtons() {
        int gray = android.graphics.Color.parseColor("#1E2436");
        btnAll.setBackgroundTintList(android.content.res.ColorStateList.valueOf(gray));
        btnHospital.setBackgroundTintList(android.content.res.ColorStateList.valueOf(gray));
        btnPolice.setBackgroundTintList(android.content.res.ColorStateList.valueOf(gray));
        btnShelter.setBackgroundTintList(android.content.res.ColorStateList.valueOf(gray));
    }

    private void toast(String msg) {
        Toast.makeText(this, msg, Toast.LENGTH_SHORT).show();
    }
}
