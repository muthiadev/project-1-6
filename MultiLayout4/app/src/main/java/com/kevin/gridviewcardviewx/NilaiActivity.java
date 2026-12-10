package com.kevin.gridviewcardviewx;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class NilaiActivity extends AppCompatActivity {

    EditText edNama, edTugas, edKehadiran, edUTS, edUAS;
    Button btHitung;
    TextView tvHasil;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_nilai);

        edNama = findViewById(R.id.edNama);
        edTugas = findViewById(R.id.edTugas);
        edKehadiran = findViewById(R.id.edKehadiran);
        edUTS = findViewById(R.id.edUTS);
        edUAS = findViewById(R.id.edUAS);
        btHitung = findViewById(R.id.btHitung);
        tvHasil = findViewById(R.id.tvHasil);

        btHitung.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hitung();
            }
        });
    }

    private void hitung() {
        String nama = edNama.getText().toString().trim();
        String sTugas = edTugas.getText().toString().trim();
        String sHadir = edKehadiran.getText().toString().trim();
        String sUts = edUTS.getText().toString().trim();
        String sUas = edUAS.getText().toString().trim();

        if (nama.isEmpty() || sTugas.isEmpty() || sHadir.isEmpty() || sUts.isEmpty() || sUas.isEmpty()) {
            Toast.makeText(this, "Semua data harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        double tugas = Double.parseDouble(sTugas);
        double hadir = Double.parseDouble(sHadir);
        double uts = Double.parseDouble(sUts);
        double uas = Double.parseDouble(sUas);

        // Bobot: Tugas 20%, Kehadiran 10%, UTS 30%, UAS 40%
        double akhir = (tugas * 0.2) + (hadir * 0.1) + (uts * 0.3) + (uas * 0.4);

        String grade;
        if (akhir >= 85) grade = "A";
        else if (akhir >= 75) grade = "B";
        else if (akhir >= 60) grade = "C";
        else if (akhir >= 50) grade = "D";
        else grade = "E";

        tvHasil.setText("Nama : " + nama
                + "\nNilai Akhir : " + String.format("%.2f", akhir)
                + "\nGrade : " + grade);
    }
}
