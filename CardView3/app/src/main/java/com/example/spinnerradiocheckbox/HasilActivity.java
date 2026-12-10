package com.example.spinnerradiocheckbox;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class HasilActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_hasil);

        ((TextView) findViewById(R.id.tvNama))
                .setText("Nama: " + getIntent().getStringExtra("nama"));
        ((TextView) findViewById(R.id.tvAlamat))
                .setText("Alamat: " + getIntent().getStringExtra("alamat"));
        ((TextView) findViewById(R.id.tvJk))
                .setText("Jenis Kelamin: " + getIntent().getStringExtra("jk"));
        ((TextView) findViewById(R.id.tvAgama))
                .setText("Agama: " + getIntent().getStringExtra("agama"));
        ((TextView) findViewById(R.id.tvHobi))
                .setText("Hobby: " + getIntent().getStringExtra("hobi"));
    }
}
