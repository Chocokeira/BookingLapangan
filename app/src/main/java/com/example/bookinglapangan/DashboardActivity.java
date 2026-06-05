package com.example.bookinglapangan;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class DashboardActivity extends AppCompatActivity {

    Button btnTambahLapangan;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_dashboard);

        btnTambahLapangan = findViewById(R.id.btnTambahLapangan);

        btnTambahLapangan.setOnClickListener(v -> {

            Intent intent = new Intent(
                    DashboardActivity.this,
                    TambahLapanganActivity.class
            );

            startActivity(intent);

        });
    }
}
