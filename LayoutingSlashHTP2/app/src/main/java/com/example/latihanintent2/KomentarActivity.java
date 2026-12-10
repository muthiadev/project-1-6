package com.example.latihanintent2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class KomentarActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_komentar);
        EditText et = findViewById(R.id.etKomentar);
        TextView tv = findViewById(R.id.tvKomentar);
        findViewById(R.id.btnKirim).setOnClickListener(v -> {
            tv.setText("Komentar kamu: " + et.getText());
            et.setText("");
        });
    }
}
