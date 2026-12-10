package com.kevin.gridviewcardviewx;

import androidx.appcompat.app.AppCompatActivity;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;

public class BangunDatarActivity extends AppCompatActivity {

    RadioGroup rgBentuk;
    EditText edUkuran1, edUkuran2;
    Button btHitungBangun;
    TextView tvHasilBangun;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bangun_datar);

        rgBentuk = findViewById(R.id.rgBentuk);
        edUkuran1 = findViewById(R.id.edUkuran1);
        edUkuran2 = findViewById(R.id.edUkuran2);
        btHitungBangun = findViewById(R.id.btHitungBangun);
        tvHasilBangun = findViewById(R.id.tvHasilBangun);

        rgBentuk.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                if (checkedId == R.id.rbPersegi) {
                    edUkuran1.setHint("Sisi");
                    edUkuran2.setVisibility(View.GONE);
                } else if (checkedId == R.id.rbPersegiPanjang) {
                    edUkuran1.setHint("Panjang");
                    edUkuran2.setHint("Lebar");
                    edUkuran2.setVisibility(View.VISIBLE);
                } else {
                    edUkuran1.setHint("Jari-jari");
                    edUkuran2.setVisibility(View.GONE);
                }
                tvHasilBangun.setText("Hasil akan tampil di sini");
            }
        });

        btHitungBangun.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                hitung();
            }
        });
    }

    private void hitung() {
        String s1 = edUkuran1.getText().toString().trim();
        String s2 = edUkuran2.getText().toString().trim();
        int id = rgBentuk.getCheckedRadioButtonId();

        if (s1.isEmpty() || (id == R.id.rbPersegiPanjang && s2.isEmpty())) {
            Toast.makeText(this, "Ukuran harus diisi", Toast.LENGTH_SHORT).show();
            return;
        }

        double a = Double.parseDouble(s1);
        double luas, keliling;
        String nama;

        if (id == R.id.rbPersegi) {
            nama = "Persegi";
            luas = a * a;
            keliling = 4 * a;
        } else if (id == R.id.rbPersegiPanjang) {
            double b = Double.parseDouble(s2);
            nama = "Persegi Panjang";
            luas = a * b;
            keliling = 2 * (a + b);
        } else {
            nama = "Lingkaran";
            luas = Math.PI * a * a;
            keliling = 2 * Math.PI * a;
        }

        tvHasilBangun.setText(nama
                + "\nLuas : " + String.format("%.2f", luas)
                + "\nKeliling : " + String.format("%.2f", keliling));
    }
}
