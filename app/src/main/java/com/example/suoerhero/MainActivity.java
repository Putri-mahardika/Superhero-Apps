package com.example.suoerhero;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

public class MainActivity extends AppCompatActivity {

    Button btnDc, btnMarvel, btnBumiLangit, btnValiant, btnTheBoys;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Inisialisasi tombol
        btnDc = findViewById(R.id.btnDc);
        btnMarvel = findViewById(R.id.btnMarvel);
        btnBumiLangit = findViewById(R.id.btnBumiLangit);
        btnValiant = findViewById(R.id.btnValiant);
        btnTheBoys = findViewById(R.id.btnTheBoys);

        // Event listener tiap tombol
        btnDc.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                replaceFragment(new DcFragment());
            }
        });

        btnMarvel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                replaceFragment(new MarvelFragment());
            }
        });

        btnBumiLangit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                replaceFragment(new BumiLangitFragment());
            }
        });

        btnValiant.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                replaceFragment(new ValiantFragment());
            }
        });

        btnTheBoys.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                replaceFragment(new TheBoysFragment());
            }
        });
    }

    // Method helper untuk berpindah Fragment
    private void replaceFragment(Fragment fragment) {
        FragmentManager fragmentManager = getSupportFragmentManager();
        fragmentManager.beginTransaction()
                .replace(R.id.fragmentContainerView, fragment)
                .setReorderingAllowed(true)
                .addToBackStack(null)
                .commit();
    }
}