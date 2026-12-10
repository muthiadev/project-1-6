package com.example.formmahasiswa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.RadioGroup;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.button.MaterialButton;
import com.google.android.material.dialog.MaterialAlertDialogBuilder;
import com.google.android.material.snackbar.Snackbar;

public class MainActivity extends AppCompatActivity {

    Spinner spinnerJurusan;
    RadioGroup radioGroupJk;
    CheckBox cbMembaca, cbOlahraga, cbMusik;
    MaterialButton btnSimpan, btnReset;
    String nim;
    TextView tvRingkasan, tvJumlahHobi;

    String[] daftarJurusan = {
            "Teknik Informatika",
            "Sistem Informasi",
            "Teknik Elektro",
            "Manajemen"
    };

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        nim = getIntent().getStringExtra("nim");
        if (nim == null) nim = "-";

        spinnerJurusan = findViewById(R.id.spinnerJurusan);
        radioGroupJk = findViewById(R.id.radioGroupJk);
        cbMembaca = findViewById(R.id.cbMembaca);
        cbOlahraga = findViewById(R.id.cbOlahraga);
        cbMusik = findViewById(R.id.cbMusik);
        btnSimpan = findViewById(R.id.btnSimpan);
        btnReset = findViewById(R.id.btnReset);
        tvRingkasan = findViewById(R.id.tvRingkasan);
        tvJumlahHobi = findViewById(R.id.tvJumlahHobi);

        // Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                this, android.R.layout.simple_spinner_dropdown_item, daftarJurusan);
        spinnerJurusan.setAdapter(adapter);

        spinnerJurusan.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                updateRingkasan();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) { }
        });

        // RadioGroup: ringkasan ikut berubah
        radioGroupJk.setOnCheckedChangeListener(new RadioGroup.OnCheckedChangeListener() {
            @Override
            public void onCheckedChanged(RadioGroup group, int checkedId) {
                updateRingkasan();
            }
        });

        // CheckBox
        CompoundButton.OnCheckedChangeListener hobiListener =
                new CompoundButton.OnCheckedChangeListener() {
                    @Override
                    public void onCheckedChanged(CompoundButton buttonView, boolean isChecked) {
                        updateRingkasan();
                    }
                };
        cbMembaca.setOnCheckedChangeListener(hobiListener);
        cbOlahraga.setOnCheckedChangeListener(hobiListener);
        cbMusik.setOnCheckedChangeListener(hobiListener);

        btnSimpan.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                simpanData();
            }
        });

        btnReset.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                resetForm();
            }
        });

        updateRingkasan();
    }

    private String ambilJenisKelamin() {
        int id = radioGroupJk.getCheckedRadioButtonId();
        if (id == R.id.radioLaki) return "Laki-laki";
        if (id == R.id.radioPerempuan) return "Perempuan";
        return "";
    }

    private int ambilHobi(StringBuilder hasil) {
        int jumlah = 0;
        if (cbMembaca.isChecked()) { hasil.append("Membaca, "); jumlah++; }
        if (cbOlahraga.isChecked()) { hasil.append("Olahraga, "); jumlah++; }
        if (cbMusik.isChecked()) { hasil.append("Musik, "); jumlah++; }
        if (jumlah > 0) {
            hasil.setLength(hasil.length() - 2);
        }
        return jumlah;
    }

    private void updateRingkasan() {
        String jurusan = spinnerJurusan.getSelectedItem().toString();
        String jk = ambilJenisKelamin();
        StringBuilder hobi = new StringBuilder();
        int jumlah = ambilHobi(hobi);

        tvJumlahHobi.setText(jumlah + " dipilih");
        tvRingkasan.setText(
                "Jurusan: " + jurusan
                        + "\nJenis Kelamin: " + (jk.isEmpty() ? "-" : jk)
                        + "\nHobi: " + (jumlah == 0 ? "-" : hobi.toString()));
    }

    private void simpanData() {
        final String jk = ambilJenisKelamin();
        if (jk.isEmpty()) {
            Snackbar.make(btnSimpan, "Pilih jenis kelamin dulu", Snackbar.LENGTH_SHORT).show();
            return;
        }

        new MaterialAlertDialogBuilder(this)
                .setTitle("Simpan data?")
                .setMessage(tvRingkasan.getText())
                .setNegativeButton("Batal", null)
                .setPositiveButton("Simpan", new android.content.DialogInterface.OnClickListener() {
                    @Override
                    public void onClick(android.content.DialogInterface dialog, int which) {
                        bukaStruk();
                    }
                })
                .show();
    }

    private void bukaStruk() {
        StringBuilder hobi = new StringBuilder();
        int jumlah = ambilHobi(hobi);

        Intent intent = new Intent(this, StrukActivity.class);
        intent.putExtra("nim", nim);
        intent.putExtra("jurusan", spinnerJurusan.getSelectedItem().toString());
        intent.putExtra("jk", ambilJenisKelamin());
        intent.putExtra("hobi", jumlah == 0 ? "-" : hobi.toString());
        startActivity(intent);

        clearForm();
    }

    private void clearForm() {
        radioGroupJk.clearCheck();
        cbMembaca.setChecked(false);
        cbOlahraga.setChecked(false);
        cbMusik.setChecked(false);
        spinnerJurusan.setSelection(0);
        updateRingkasan();
    }

    private void resetForm() {
        clearForm();
        Snackbar.make(btnReset, "Form dikosongkan", Snackbar.LENGTH_SHORT).show();
    }
}
