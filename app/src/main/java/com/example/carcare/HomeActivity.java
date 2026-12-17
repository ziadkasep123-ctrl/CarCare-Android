package com.example.carcare;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class HomeActivity extends AppCompatActivity {
    private final ArrayList<Service> services = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        TextView welcomeText = findViewById(R.id.welcomeText);
        RecyclerView recyclerView = findViewById(R.id.servicesRecyclerView);
        Button contactButton = findViewById(R.id.contactButton);

        welcomeText.setText("Car maintenance, made simple.");

        services.add(new Service("Oil Change",
                "Engine oil and filter replacement to keep your engine healthy.",
                "From EGP 650", "30–45 min"));
        services.add(new Service("Brake Inspection",
                "Check brake pads, discs, and braking performance.",
                "From EGP 400", "30 min"));
        services.add(new Service("Battery Check",
                "Test battery health and charging system.",
                "From EGP 250", "15–20 min"));
        services.add(new Service("Tire Service",
                "Tire pressure, condition, and wheel balancing check.",
                "From EGP 350", "30–60 min"));

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(new ServiceAdapter(services, service -> {
            Intent intent = new Intent(HomeActivity.this, ServiceDetailsActivity.class);
            intent.putExtra("service_name", service.getName());
            intent.putExtra("service_description", service.getDescription());
            intent.putExtra("service_price", service.getPrice());
            intent.putExtra("service_duration", service.getDuration());
            startActivity(intent);
        }));

        contactButton.setOnClickListener(v -> {
            Toast.makeText(this, "Contact: 0100 123 4567", Toast.LENGTH_SHORT).show();
            Intent dialIntent = new Intent(Intent.ACTION_DIAL);
            dialIntent.setData(android.net.Uri.parse("tel:01001234567"));
            startActivity(dialIntent);
        });
    }
}
