package com.example.formmahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.view.inputmethod.EditorInfo;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.textfield.TextInputEditText;
import com.google.android.material.textfield.TextInputLayout;

public class LoginActivity extends AppCompatActivity {

    // Akun tetap (simulasi, tanpa server/database)
    private static final String NIM_BENAR = "24071008";
    private static final String PASSWORD_BENAR = "123456";

    TextInputLayout tilNim, tilPassword;
    TextInputEditText etNim, etPassword;
    MaterialButton btnMasuk;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        tilNim = findViewById(R.id.tilNim);
        tilPassword = findViewById(R.id.tilPassword);
        etNim = findViewById(R.id.etNim);
        etPassword = findViewById(R.id.etPassword);
        btnMasuk = findViewById(R.id.btnMasuk);

        btnMasuk.setOnClickListener(v -> prosesLogin());

        etPassword.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_DONE) {
                prosesLogin();
                return true;
            }
            return false;
        });
    }

    private void prosesLogin() {
        tilNim.setError(null);
        tilPassword.setError(null);

        String nim = etNim.getText() == null ? "" : etNim.getText().toString().trim();
        String password = etPassword.getText() == null ? "" : etPassword.getText().toString();

        if (nim.isEmpty()) {
            tilNim.setError("NIM wajib diisi");
            return;
        }
        if (password.isEmpty()) {
            tilPassword.setError("Password wajib diisi");
            return;
        }

        if (nim.equals(NIM_BENAR) && password.equals(PASSWORD_BENAR)) {
            Intent intent = new Intent(this, MainActivity.class);
            intent.putExtra("nim", nim);
            startActivity(intent);
            finish();
        } else {
            tilPassword.setError("NIM atau password salah");
        }
    }
}
