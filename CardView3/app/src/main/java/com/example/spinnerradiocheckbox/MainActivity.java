package com.example.spinnerradiocheckbox;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.RadioButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText edNama, edAlamat;
    RadioGroup rgJk;
    Spinner spAgama;
    CheckBox cbBadminton, cbBerenang;
    Button btnKirim;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        edNama = findViewById(R.id.edNamaPeserta);
        edAlamat = findViewById(R.id.edAlamat);
        rgJk = findViewById(R.id.rgJenisKelamin);
        spAgama = findViewById(R.id.spAgama);
        cbBadminton = findViewById(R.id.cbBadminton);
        cbBerenang = findViewById(R.id.cbBerenang);
        btnKirim = findViewById(R.id.btnKirim);

        btnKirim.setOnClickListener(v -> {
            String nama = edNama.getText().toString().trim();
            String alamat = edAlamat.getText().toString().trim();
            int idJk = rgJk.getCheckedRadioButtonId();

            if (nama.isEmpty() || alamat.isEmpty() || idJk == -1) {
                Toast.makeText(this, "Lengkapi data dulu", Toast.LENGTH_SHORT).show();
                return;
            }

            String jk = ((RadioButton) findViewById(idJk)).getText().toString();
            String agama = spAgama.getSelectedItem().toString();

            StringBuilder hobi = new StringBuilder();
            if (cbBadminton.isChecked()) hobi.append("Badminton, ");
            if (cbBerenang.isChecked()) hobi.append("Berenang, ");
            String hobiStr = hobi.length() > 0
                    ? hobi.substring(0, hobi.length() - 2) : "-";

            Intent i = new Intent(MainActivity.this, HasilActivity.class);
            i.putExtra("nama", nama);
            i.putExtra("alamat", alamat);
            i.putExtra("jk", jk);
            i.putExtra("agama", agama);
            i.putExtra("hobi", hobiStr);
            startActivity(i);
        });
    }
}
