package com.example.formmahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class StrukActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_struk);

        Intent data = getIntent();
        String nim = ambil(data.getStringExtra("nim"));
        String jurusan = ambil(data.getStringExtra("jurusan"));
        String jk = ambil(data.getStringExtra("jk"));
        String hobi = ambil(data.getStringExtra("hobi"));

        Date sekarang = new Date();
        String tanggal = new SimpleDateFormat("dd MMM yyyy, HH:mm", new Locale("id", "ID"))
                .format(sekarang);
        String nomor = "STR-" + new SimpleDateFormat("yyyyMMdd-HHmmss", Locale.US)
                .format(sekarang);

        ((TextView) findViewById(R.id.tvStrukNomor)).setText(nomor);
        ((TextView) findViewById(R.id.tvStrukTanggal)).setText(tanggal);
        ((TextView) findViewById(R.id.tvStrukNim)).setText(nim);
        ((TextView) findViewById(R.id.tvStrukJurusan)).setText(jurusan);
        ((TextView) findViewById(R.id.tvStrukJk)).setText(jk);
        ((TextView) findViewById(R.id.tvStrukHobi)).setText(hobi);

        MaterialButton btnIsiLagi = findViewById(R.id.btnIsiLagi);
        MaterialButton btnKeluar = findViewById(R.id.btnKeluar);

        btnIsiLagi.setOnClickListener(v -> finish());

        btnKeluar.setOnClickListener(v -> {
            Intent keLogin = new Intent(this, LoginActivity.class);
            keLogin.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(keLogin);
        });
    }

    private String ambil(String s) {
        return (s == null || s.isEmpty()) ? "-" : s;
    }
}
