package com.example.resq;

import android.Manifest;
import android.content.Intent;
import android.content.SharedPreferences;
import android.content.pm.PackageManager;
import android.location.Location;
import android.net.Uri;
import android.os.Bundle;
import android.telephony.SmsManager;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.core.content.ContextCompat;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import com.google.android.gms.location.FusedLocationProviderClient;
import com.google.android.gms.location.LocationServices;

import java.util.HashSet;
import java.util.Set;

public class MainActivity extends AppCompatActivity {

    private static final int REQ_CALL = 101;
    private static final int REQ_SMS = 102;
    private static final int REQ_LOCATION = 103;

    Button btnSOS;
    TextView navSOS, navNearby, navContacts, navTracking;

    FusedLocationProviderClient fusedLocationClient;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Location client
        fusedLocationClient = LocationServices.getFusedLocationProviderClient(this);

        // Edge-to-edge padding
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main),
                (v, insets) -> {
                    Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
                    v.setPadding(systemBars.left, systemBars.top,
                            systemBars.right, systemBars.bottom);
                    return insets;
                });

        // Views
        btnSOS = findViewById(R.id.btnSOS);

        navSOS = findViewById(R.id.navSOS);
        navNearby = findViewById(R.id.navNearby);
        navContacts = findViewById(R.id.navContacts);
        navTracking = findViewById(R.id.navTracking);

        // SOS CLICK
        btnSOS.setOnClickListener(v -> {
            getUserLocation();
            makeEmergencyCallDirect();
        });

        // Bottom navigation
        navNearby.setOnClickListener(v ->
                startActivity(new Intent(this, NearbyActivity.class)));

        navContacts.setOnClickListener(v ->
                startActivity(new Intent(this, ContactsActivity.class)));

        navTracking.setOnClickListener(v ->
                startActivity(new Intent(this, TrackingActivity.class)));
    }

    // SOS FLOW

    private void getUserLocation() {

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.ACCESS_FINE_LOCATION) != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.ACCESS_FINE_LOCATION},
                    REQ_LOCATION
            );
            return;
        }

        fusedLocationClient.getCurrentLocation(
                com.google.android.gms.location.Priority.PRIORITY_HIGH_ACCURACY,
                null
        ).addOnSuccessListener(location -> {

            if (location != null) {
                double lat = location.getLatitude();
                double lon = location.getLongitude();

                Toast.makeText(
                        this,
                        "Location: " + lat + ", " + lon,
                        Toast.LENGTH_LONG
                ).show();

                sendSMSToContacts(location);

            } else {
                Toast.makeText(
                        this,
                        "Unable to get GPS fix. Move to open area.",
                        Toast.LENGTH_LONG
                ).show();
            }
        });
    }

    // DIRECT CALL

    private void makeEmergencyCallDirect() {

        if (ContextCompat.checkSelfPermission(this,
                Manifest.permission.CALL_PHONE)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.CALL_PHONE},
                    REQ_CALL
            );
            return;
        }

        Intent intent = new Intent(Intent.ACTION_CALL);
        intent.setData(Uri.parse("tel:112"));
        startActivity(intent);
    }

    // SMS

    private void sendSMSToContacts(Location location) {

        if (ActivityCompat.checkSelfPermission(this,
                Manifest.permission.SEND_SMS)
                != PackageManager.PERMISSION_GRANTED) {

            ActivityCompat.requestPermissions(
                    this,
                    new String[]{Manifest.permission.SEND_SMS},
                    REQ_SMS
            );
            return;
        }

        Set<String> contacts = getSavedContacts();

        if (contacts.isEmpty()) {
            Toast.makeText(this,
                    "No emergency contacts added",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        String message =
                "🚨 EMERGENCY SOS 🚨\n" +
                        "I need help!\n" +
                        "My location:\n" +
                        "https://maps.google.com/?q="
                        + location.getLatitude() + ","
                        + location.getLongitude();

        SmsManager smsManager = SmsManager.getDefault();

        for (String number : contacts) {
            smsManager.sendTextMessage(number, null, message, null, null);
        }

        Toast.makeText(this,
                "SOS sent to emergency contacts",
                Toast.LENGTH_LONG).show();
    }

    private Set<String> getSavedContacts() {
        SharedPreferences prefs =
                getSharedPreferences("SOS_CONTACTS", MODE_PRIVATE);
        return prefs.getStringSet("numbers", new HashSet<>());
    }

    // PERMISSIONS

    @Override
    public void onRequestPermissionsResult(
            int requestCode,
            @NonNull String[] permissions,
            @NonNull int[] grantResults) {

        super.onRequestPermissionsResult(requestCode, permissions, grantResults);

        if (grantResults.length == 0 ||
                grantResults[0] != PackageManager.PERMISSION_GRANTED) {

            Toast.makeText(this,
                    "Permission denied",
                    Toast.LENGTH_SHORT).show();
            return;
        }

        // Retry SOS after permission granted
        if (requestCode == REQ_CALL ||
                requestCode == REQ_LOCATION ||
                requestCode == REQ_SMS) {

            getUserLocation();
        }
    }
}
