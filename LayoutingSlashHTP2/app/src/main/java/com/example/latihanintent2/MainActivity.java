package com.example.latihanintent2;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);
        findViewById(R.id.btnProfil).setOnClickListener(v -> startActivity(new Intent(this, ProfilActivity.class)));
        findViewById(R.id.btnRegister).setOnClickListener(v -> startActivity(new Intent(this, RegisterActivity.class)));
        findViewById(R.id.btnNilai).setOnClickListener(v -> startActivity(new Intent(this, NilaiWawancara.class)));
        findViewById(R.id.btnAbout).setOnClickListener(v -> startActivity(new Intent(this, AboutActivity.class)));
        findViewById(R.id.btnKomentar).setOnClickListener(v -> startActivity(new Intent(this, KomentarActivity.class)));
    }
}
