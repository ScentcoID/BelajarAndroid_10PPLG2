package com.example.belajarandroid_10pplg2;

import android.content.Context;
import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class page1 extends AppCompatActivity {

    TextView tv1;
    EditText ed1, ed2;
    Button btn1, btn2;
    SharedPreferences sp;
    String namabandStr, asalsekolahsStr;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_page1);

        tv1 = findViewById(R.id.tv1);
        ed1 = findViewById(R.id.ed1);
        ed2 = findViewById(R.id.ed2);
        btn1 = findViewById(R.id.btn1);
        btn2 = findViewById(R.id.btn2);

        sp = getSharedPreferences("MyUserPrefs", Context.MODE_PRIVATE);

        btn1.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                namabandStr     = ed1.getText().toString();
                asalsekolahsStr = ed2.getText().toString();
                SharedPreferences.Editor editor = sp.edit();

                editor.putString("Nama Band", namabandStr);
                editor.putString("Asal Sekolah", asalsekolahsStr);
                editor.commit();
                Toast.makeText(page1.this, "Band Mu Telah Terdaftar!", Toast.LENGTH_LONG).show();
            }
        });

        btn2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                Intent intent = new Intent(page1.this, page2.class);
                startActivity(intent);

            }
        });


    }
}