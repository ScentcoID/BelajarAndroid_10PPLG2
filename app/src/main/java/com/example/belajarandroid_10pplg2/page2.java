package com.example.belajarandroid_10pplg2;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class page2 extends AppCompatActivity {

    TextView tv5, tv6;
    Button btn3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page2);

        tv5 = findViewById(R.id.tv5);
        tv6 = findViewById(R.id.tv6);
        btn3 = findViewById(R.id.btn3);
        SharedPreferences sp = getApplicationContext().getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);
        String namabandStr = sp.getString("Nama Band", "");
        String asalsekolahStr = sp.getString("Asal Sekolah", "");

        tv5.setText(namabandStr);
        tv6.setText(asalsekolahStr);


    }
}