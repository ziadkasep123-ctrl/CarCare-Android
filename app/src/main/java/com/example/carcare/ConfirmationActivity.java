package com.example.carcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ConfirmationActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_confirmation);

        String summary = "Booking request received!\n\n"
                + "Customer: " + getIntent().getStringExtra("customer_name") + "\n"
                + "Phone: " + getIntent().getStringExtra("phone_number") + "\n"
                + "Car: " + getIntent().getStringExtra("car_model") + "\n"
                + "Date: " + getIntent().getStringExtra("preferred_date") + "\n"
                + "Service: " + getIntent().getStringExtra("service_name") + "\n"
                + "Estimated price: " + getIntent().getStringExtra("service_price");

        ((TextView) findViewById(R.id.confirmationSummary)).setText(summary);

        Button homeButton = findViewById(R.id.backHomeButton);
        homeButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, HomeActivity.class);
            intent.addFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_NEW_TASK);
            startActivity(intent);
            finish();
        });
    }
}
