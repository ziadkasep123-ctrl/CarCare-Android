package com.example.carcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class ServiceDetailsActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_service_details);

        String name = getIntent().getStringExtra("service_name");
        String description = getIntent().getStringExtra("service_description");
        String price = getIntent().getStringExtra("service_price");
        String duration = getIntent().getStringExtra("service_duration");

        ((TextView) findViewById(R.id.detailName)).setText(name);
        ((TextView) findViewById(R.id.detailDescription)).setText(description);
        ((TextView) findViewById(R.id.detailPrice)).setText(price);
        ((TextView) findViewById(R.id.detailDuration)).setText("Estimated time: " + duration);

        Button bookButton = findViewById(R.id.bookButton);
        bookButton.setOnClickListener(v -> {
            Intent intent = new Intent(this, BookingActivity.class);
            intent.putExtra("service_name", name);
            intent.putExtra("service_price", price);
            startActivity(intent);
        });
    }
}
