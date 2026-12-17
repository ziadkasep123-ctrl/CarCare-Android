package com.example.carcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;

public class BookingActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_booking);

        String serviceName = getIntent().getStringExtra("service_name");
        String servicePrice = getIntent().getStringExtra("service_price");

        TextView selectedService = findViewById(R.id.selectedService);
        selectedService.setText("Selected service: " + serviceName + " (" + servicePrice + ")");

        EditText customerName = findViewById(R.id.customerName);
        EditText phoneNumber = findViewById(R.id.phoneNumber);
        EditText carModel = findViewById(R.id.carModel);
        EditText preferredDate = findViewById(R.id.preferredDate);
        CheckBox termsCheckBox = findViewById(R.id.termsCheckBox);
        Button confirmButton = findViewById(R.id.confirmBookingButton);

        confirmButton.setOnClickListener(v -> {
            String name = customerName.getText().toString().trim();
            String phone = phoneNumber.getText().toString().trim();
            String car = carModel.getText().toString().trim();
            String date = preferredDate.getText().toString().trim();

            if (name.isEmpty() || phone.isEmpty() || car.isEmpty() || date.isEmpty()) {
                Toast.makeText(this, "Please complete all fields.", Toast.LENGTH_SHORT).show();
                return;
            }
            if (phone.length() < 10) {
                phoneNumber.setError("Enter a valid phone number");
                return;
            }
            if (!termsCheckBox.isChecked()) {
                Toast.makeText(this, "Please confirm the booking information.", Toast.LENGTH_SHORT).show();
                return;
            }

            new AlertDialog.Builder(this)
                    .setTitle("Confirm booking")
                    .setMessage("Do you want to submit your maintenance booking?")
                    .setPositiveButton("Confirm", (dialog, which) -> {
                        Intent intent = new Intent(this, ConfirmationActivity.class);
                        intent.putExtra("customer_name", name);
                        intent.putExtra("phone_number", phone);
                        intent.putExtra("car_model", car);
                        intent.putExtra("preferred_date", date);
                        intent.putExtra("service_name", serviceName);
                        intent.putExtra("service_price", servicePrice);
                        startActivity(intent);
                    })
                    .setNegativeButton("Edit", null)
                    .show();
        });
    }
}
