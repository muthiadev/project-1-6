package com.kevin.gridviewcardviewx;

import androidx.appcompat.app.AppCompatActivity;
import androidx.cardview.widget.CardView;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.GridView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    CardView cvNilai;
    GridView gvMenu;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        cvNilai = findViewById(R.id.cvNilai);
        gvMenu = findViewById(R.id.gvMenu);

        // CardView -> pindah ke NilaiActivity dengan Intent
        cvNilai.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                Intent x = new Intent(MainActivity.this, NilaiActivity.class);
                startActivity(x);
            }
        });

        // Data menu untuk GridView
        List<MenuItem> menu = new ArrayList<>();
        menu.add(new MenuItem("Bangun Datar", R.drawable.ic_shapes));
        menu.add(new MenuItem("Register New User", R.drawable.ic_person_add));
        menu.add(new MenuItem("Tentang Aplikasi", R.drawable.ic_info));
        menu.add(new MenuItem("Exit", R.drawable.ic_exit));

        gvMenu.setAdapter(new MenuAdapter(this, menu));
        gvMenu.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                switch (position) {
                    case 0:
                        startActivity(new Intent(MainActivity.this, BangunDatarActivity.class));
                        break;
                    case 1:
                        startActivity(new Intent(MainActivity.this, RegisterActivity.class));
                        break;
                    case 2:
                        startActivity(new Intent(MainActivity.this, AboutActivity.class));
                        break;
                    case 3:
                        finish();
                        break;
                }
            }
        });
    }
}
