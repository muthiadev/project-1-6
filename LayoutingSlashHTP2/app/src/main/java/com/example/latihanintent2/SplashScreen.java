package com.example.latihanintent2;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class SplashScreen extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash_screen);
        Button btn = findViewById(R.id.btnDashboard);
        btn.setOnClickListener(v -> {
            startActivity(new Intent(SplashScreen.this, MainActivity.class));
            finish();
        });
    }
}
