package com.ucucite.fundify;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MyProfile_activity extends AppCompatActivity {

    // Declare views for Basic Information
    private LinearLayout basicInfoSection, basicInfoFields;
    private TextView basicInfoStatus;
    private EditText purposeOfLoan, completeAddress, email;

    // Declare views for Contact Information
    private LinearLayout contactInfoSection, contactInfoFields;
    private TextView contactInfoStatus;
    private EditText contact1Name, contact1Phone, contact1Relationship;
    private EditText contact2Name, contact2Phone, contact2Relationship;

    // Declare views for ID Information
    private LinearLayout idInfoSection, idInfoFields;
    private TextView idInfoStatus;
    ImageButton backButton;

    private EditText idType, firstName, middleName, lastName, idNumber, dateOfBirth, gender, maritalStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_my_profile);

        backButton = findViewById(R.id.back_button);
        backButton.setOnClickListener(v -> finish()); // Closes the activity

        // Initialize Basic Information views
        basicInfoSection = findViewById(R.id.basic_info_section);
        basicInfoFields = findViewById(R.id.basic_info_fields);
        basicInfoStatus = findViewById(R.id.basic_info_status);
        purposeOfLoan = findViewById(R.id.purpose_of_loan);
        completeAddress = findViewById(R.id.complete_address);
        email = findViewById(R.id.email);

        // Initialize Contact Information views
        contactInfoSection = findViewById(R.id.contact_info_section);
        contactInfoFields = findViewById(R.id.contact_info_fields);
        contactInfoStatus = findViewById(R.id.contact_info_status);
        contact1Name = findViewById(R.id.contact1_name);
        contact1Phone = findViewById(R.id.contact1_phone);
        contact1Relationship = findViewById(R.id.contact1_relationship);
        contact2Name = findViewById(R.id.contact2_name);
        contact2Phone = findViewById(R.id.contact2_phone);
        contact2Relationship = findViewById(R.id.contact2_relationship);

        // Initialize ID Information views
        idInfoSection = findViewById(R.id.id_info_section);
        idInfoFields = findViewById(R.id.id_info_fields);
        idInfoStatus = findViewById(R.id.id_info_status);
        idType = findViewById(R.id.id_type);
        firstName = findViewById(R.id.first_name);
        middleName = findViewById(R.id.middle_name);
        lastName = findViewById(R.id.last_name);
        idNumber = findViewById(R.id.id_number);
        dateOfBirth = findViewById(R.id.date_of_birth);
        gender = findViewById(R.id.gender);
        maritalStatus = findViewById(R.id.marital_status);

        // Set click listeners for each section to toggle visibility
        basicInfoSection.setOnClickListener(v -> toggleSection(basicInfoFields));
        contactInfoSection.setOnClickListener(v -> toggleSection(contactInfoFields));
        idInfoSection.setOnClickListener(v -> toggleSection(idInfoFields));

        // Add TextWatcher to monitor input fields and update status
        setupTextWatchers();
    }

    // Toggle visibility of the input fields section
    private void toggleSection(LinearLayout fields) {
        if (fields.getVisibility() == View.VISIBLE) {
            fields.setVisibility(View.GONE);
        } else {
            fields.setVisibility(View.VISIBLE);
        }
    }

    // Setup TextWatchers to monitor field inputs and update section status
    private void setupTextWatchers() {
        // Basic Information TextWatcher
        TextWatcher basicInfoWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                boolean allFilled = !purposeOfLoan.getText().toString().trim().isEmpty() &&
                        !completeAddress.getText().toString().trim().isEmpty() &&
                        !email.getText().toString().trim().isEmpty();
                basicInfoStatus.setText(allFilled ? "Completed" : "Not completed");
            }
        };
        purposeOfLoan.addTextChangedListener(basicInfoWatcher);
        completeAddress.addTextChangedListener(basicInfoWatcher);
        email.addTextChangedListener(basicInfoWatcher);

        // Contact Information TextWatcher
        TextWatcher contactInfoWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                boolean allFilled = !contact1Name.getText().toString().trim().isEmpty() &&
                        !contact1Phone.getText().toString().trim().isEmpty() &&
                        !contact1Relationship.getText().toString().trim().isEmpty() &&
                        !contact2Name.getText().toString().trim().isEmpty() &&
                        !contact2Phone.getText().toString().trim().isEmpty() &&
                        !contact2Relationship.getText().toString().trim().isEmpty();
                contactInfoStatus.setText(allFilled ? "Completed" : "Not completed");
            }
        };
        contact1Name.addTextChangedListener(contactInfoWatcher);
        contact1Phone.addTextChangedListener(contactInfoWatcher);
        contact1Relationship.addTextChangedListener(contactInfoWatcher);
        contact2Name.addTextChangedListener(contactInfoWatcher);
        contact2Phone.addTextChangedListener(contactInfoWatcher);
        contact2Relationship.addTextChangedListener(contactInfoWatcher);

        // ID Information TextWatcher
        TextWatcher idInfoWatcher = new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {}
            @Override
            public void afterTextChanged(Editable s) {
                boolean allFilled = !idType.getText().toString().trim().isEmpty() &&
                        !firstName.getText().toString().trim().isEmpty() &&
                        !middleName.getText().toString().trim().isEmpty() &&
                        !lastName.getText().toString().trim().isEmpty() &&
                        !idNumber.getText().toString().trim().isEmpty() &&
                        !dateOfBirth.getText().toString().trim().isEmpty() &&
                        !gender.getText().toString().trim().isEmpty() &&
                        !maritalStatus.getText().toString().trim().isEmpty();
                idInfoStatus.setText(allFilled ? "Completed" : "Not completed");
            }
        };
        idType.addTextChangedListener(idInfoWatcher);
        firstName.addTextChangedListener(idInfoWatcher);
        middleName.addTextChangedListener(idInfoWatcher);
        lastName.addTextChangedListener(idInfoWatcher);
        idNumber.addTextChangedListener(idInfoWatcher);
        dateOfBirth.addTextChangedListener(idInfoWatcher);
        gender.addTextChangedListener(idInfoWatcher);
        maritalStatus.addTextChangedListener(idInfoWatcher);
    }
}