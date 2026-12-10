package com.example.latihanintent2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RegisterActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);
        EditText etNama = findViewById(R.id.etNama);
        EditText etEmail = findViewById(R.id.etEmail);
        EditText etPosisi = findViewById(R.id.etPosisi);
        findViewById(R.id.btnDaftar).setOnClickListener(v -> {
            String nama = etNama.getText().toString().trim();
            if (nama.isEmpty() || etEmail.getText().toString().trim().isEmpty()) {
                Toast.makeText(this, "Nama dan email wajib diisi", Toast.LENGTH_SHORT).show();
                return;
            }
            Toast.makeText(this, "Pendaftaran berhasil: " + nama + " (" + etPosisi.getText() + ")", Toast.LENGTH_LONG).show();
            finish();
        });
    }
}
