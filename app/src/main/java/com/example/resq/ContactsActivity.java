package com.example.resq;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class ContactsActivity extends AppCompatActivity {

    LinearLayout contactsContainer;
    Button btnAdd;

    TextView navSOS, navNearby, navContacts, navTracking;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.contacts);

        contactsContainer = findViewById(R.id.contactsContainer);
        btnAdd = findViewById(R.id.btnAdd);

        navSOS = findViewById(R.id.navSOS);
        navNearby = findViewById(R.id.navNearby);
        navContacts = findViewById(R.id.navContacts);
        navTracking = findViewById(R.id.navTracking);

        // ADD CONTACT
        btnAdd.setOnClickListener(v -> showAddDialog());

        // BOTTOM NAVIGATION (FIXES STUCK ISSUE)
        navSOS.setOnClickListener(v ->
                startActivity(new Intent(this, MainActivity.class)));

        navNearby.setOnClickListener(v ->
                startActivity(new Intent(this, NearbyActivity.class)));

        navTracking.setOnClickListener(v ->
                startActivity(new Intent(this, TrackingActivity.class)));
    }

    private void showAddDialog() {
        View dialogView = LayoutInflater.from(this)
                .inflate(R.layout.dialog_add_contact, null);

        TextView etName = dialogView.findViewById(R.id.etName);
        TextView etPhone = dialogView.findViewById(R.id.etPhone);

        new AlertDialog.Builder(this)
                .setTitle("Add Contact")
                .setView(dialogView)
                .setPositiveButton("Add", (d, w) ->
                        addContact(etName.getText().toString(),
                                etPhone.getText().toString()))
                .setNegativeButton("Cancel", null)
                .show();
    }

    private void addContact(String name, String phone) {
        View contactView = LayoutInflater.from(this)
                .inflate(R.layout.contact_item, contactsContainer, false);

        ((TextView) contactView.findViewById(R.id.txtName)).setText(name);
        ((TextView) contactView.findViewById(R.id.txtPhone)).setText(phone);

        contactsContainer.addView(contactView);
    }
}
