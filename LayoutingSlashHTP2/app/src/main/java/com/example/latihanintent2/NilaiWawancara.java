package com.example.latihanintent2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class NilaiWawancara extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nilai_wawancara);
        EditText a = findViewById(R.id.etKomunikasi);
        EditText b = findViewById(R.id.etPengetahuan);
        EditText c = findViewById(R.id.etSikap);
        TextView hasil = findViewById(R.id.tvHasil);
        findViewById(R.id.btnHitung).setOnClickListener(v -> {
            try {
                double rata = (Integer.parseInt(a.getText().toString())
                        + Integer.parseInt(b.getText().toString())
                        + Integer.parseInt(c.getText().toString())) / 3.0;
                hasil.setText(String.format("Rata-rata: %.1f - %s", rata, rata >= 70 ? "LULUS" : "TIDAK LULUS"));
            } catch (NumberFormatException e) {
                Toast.makeText(this, "Isi semua nilai dengan angka", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
