package com.kevin.gridviewcardviewx;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

public class RegisterActivity extends AppCompatActivity {

    EditText edRegNama, edRegEmail, edRegPassword;
    Button btDaftar;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_register);

        edRegNama = findViewById(R.id.edRegNama);
        edRegEmail = findViewById(R.id.edRegEmail);
        edRegPassword = findViewById(R.id.edRegPassword);
        btDaftar = findViewById(R.id.btDaftar);

        btDaftar.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String nama = edRegNama.getText().toString().trim();
                String email = edRegEmail.getText().toString().trim();
                String pass = edRegPassword.getText().toString();

                if (nama.isEmpty() || email.isEmpty() || pass.isEmpty()) {
                    Toast.makeText(RegisterActivity.this, "Semua data harus diisi", Toast.LENGTH_SHORT).show();
                } else {
                    Toast.makeText(RegisterActivity.this, "User " + nama + " berhasil didaftarkan", Toast.LENGTH_LONG).show();
                    finish();
                }
            }
        });
    }
}
