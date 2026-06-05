package com.example.bookinglapangan;

import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class TambahLapanganActivity extends AppCompatActivity {

    private EditText etNamaLapangan, etHarga;
    private Button btnSimpan;

    private DatabaseReference databaseReference;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_tambah_lapangan);

        etNamaLapangan = findViewById(R.id.etNamaLapangan);
        etHarga = findViewById(R.id.etHarga);
        btnSimpan = findViewById(R.id.btnSimpan);

        FirebaseDatabase database = FirebaseDatabase.getInstance(
                "https://booking-lapangan-5489e-default-rtdb.asia-southeast1.firebasedatabase.app"
        );

        databaseReference = database.getReference("lapangan");

        btnSimpan.setOnClickListener(v -> {

            String nama = etNamaLapangan.getText().toString().trim();
            String harga = etHarga.getText().toString().trim();

            if (nama.isEmpty()) {
                etNamaLapangan.setError("Nama lapangan wajib diisi");
                return;
            }

            if (harga.isEmpty()) {
                etHarga.setError("Harga wajib diisi");
                return;
            }

            String id = databaseReference.push().getKey();

            Lapangan lapangan = new Lapangan(
                    nama,
                    harga
            );

            databaseReference
                    .child(id)
                    .setValue(lapangan)
                    .addOnSuccessListener(unused -> {

                        Toast.makeText(
                                TambahLapanganActivity.this,
                                "BERHASIL SIMPAN",
                                Toast.LENGTH_LONG
                        ).show();

                        Log.d(
                                "FIREBASE",
                                "DATA BERHASIL DISIMPAN"
                        );

                        etNamaLapangan.setText("");
                        etHarga.setText("");
                    })
                    .addOnFailureListener(e -> {

                        Toast.makeText(
                                TambahLapanganActivity.this,
                                "ERROR : " + e.getMessage(),
                                Toast.LENGTH_LONG
                        ).show();

                        Log.e(
                                "FIREBASE",
                                e.getMessage()
                        );
                    });
        });
    }
}
