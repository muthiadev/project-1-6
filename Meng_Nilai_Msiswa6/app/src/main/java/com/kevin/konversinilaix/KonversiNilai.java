package com.kevin.konversinilaix;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class KonversiNilai extends AppCompatActivity {
    EditText edNama, edTugas, edKehadiran, edUTS, edUAS, edNilaiAngka, edNilaiHuruf;
    Button btHitung, btReset;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_konversi_nilai);

        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
        }

        edNama = findViewById(R.id.edNama);
        edTugas = findViewById(R.id.edTugas);
        edKehadiran = findViewById(R.id.edKehadiran);
        edUTS = findViewById(R.id.edUTS);
        edUAS = findViewById(R.id.edUAS);
        edNilaiAngka = findViewById(R.id.edNilaiAngka);
        edNilaiHuruf = findViewById(R.id.edNilaiHuruf);
        btHitung = findViewById(R.id.btHitung);
        btReset = findViewById(R.id.btReset);

        btHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                if (edNama.getText().toString().trim().isEmpty()
                        || edTugas.getText().toString().trim().isEmpty()
                        || edKehadiran.getText().toString().trim().isEmpty()
                        || edUTS.getText().toString().trim().isEmpty()
                        || edUAS.getText().toString().trim().isEmpty()) {
                    Toast.makeText(KonversiNilai.this, R.string.pesan_kosong, Toast.LENGTH_SHORT).show();
                    return;
                }

                float tugas = Float.parseFloat(edTugas.getText().toString());
                float kehadiran = Float.parseFloat(edKehadiran.getText().toString());
                float uts = Float.parseFloat(edUTS.getText().toString());
                float uas = Float.parseFloat(edUAS.getText().toString());

                if (tugas > 100 || kehadiran > 100 || uts > 100 || uas > 100) {
                    Toast.makeText(KonversiNilai.this, R.string.pesan_range, Toast.LENGTH_SHORT).show();
                    return;
                }

                double nilai_angka = (0.2 * tugas) + (0.1 * kehadiran) + (0.3 * uts) + (0.4 * uas);
                String nilai_huruf;

                if (nilai_angka >= 80) {
                    nilai_huruf = "A";
                } else if (nilai_angka >= 70) {
                    nilai_huruf = "B";
                } else if (nilai_angka >= 60) {
                    nilai_huruf = "C";
                } else if (nilai_angka >= 50) {
                    nilai_huruf = "D";
                } else {
                    nilai_huruf = "E";
                }

                edNilaiAngka.setText(String.format(java.util.Locale.US, "%.2f", nilai_angka));
                edNilaiHuruf.setText(nilai_huruf);
            }
        });

        btReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                edNama.setText("");
                edTugas.setText("");
                edKehadiran.setText("");
                edUTS.setText("");
                edUAS.setText("");
                edNilaiAngka.setText("");
                edNilaiHuruf.setText("");
                edNama.requestFocus();
            }
        });
    }

    @Override
    public boolean onSupportNavigateUp() {
        finish();
        return true;
    }
}
