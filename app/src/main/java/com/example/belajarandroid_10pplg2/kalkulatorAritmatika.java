package com.example.belajarandroid_10pplg2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class kalkulatorAritmatika extends AppCompatActivity {

        EditText edAngka1;
        EditText edAngka2;
        Button btnTambah;
        Button btnKurang;
        Button btnKali;
        Button btnBagi;
        Button btnClear;
        TextView txtHasil;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            EdgeToEdge.enable(this);
            setContentView(R.layout.kalkulatoraritmatika_layout);

            edAngka1 = findViewById(R.id.edAngka1);
            edAngka2 = findViewById(R.id.edAngka2);
            btnTambah = findViewById(R.id.btnTambah);
            btnKurang = findViewById(R.id.btnKurang);
            btnKali = findViewById(R.id.btnKali);
            btnBagi = findViewById(R.id.btnBagi);
            txtHasil = findViewById(R.id.txtHasil);
            btnClear = findViewById(R.id.btnClear);

            btnTambah.setOnClickListener(v -> {
                int a = Integer.parseInt(edAngka1.getText().toString());
                int b = Integer.parseInt(edAngka2.getText().toString());
                txtHasil.setText("Hasil : " + (a + b));
            });

            btnKurang.setOnClickListener(v -> {
                int a = Integer.parseInt(edAngka1.getText().toString());
                int b = Integer.parseInt(edAngka2.getText().toString());
                txtHasil.setText("Hasil : " + (a - b));
            });

            btnKali.setOnClickListener(v -> {
                int a = Integer.parseInt(edAngka1.getText().toString());
                int b = Integer.parseInt(edAngka2.getText().toString());
                txtHasil.setText("Hasil : " + (a * b));
            });

            btnBagi.setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    int angka1 = Integer.parseInt(edAngka1.getText().toString());
                    int angka2 = Integer.parseInt(edAngka2.getText().toString());
                    float hasil = (float) angka1 / angka2;
                    txtHasil.setText("Hasil : "+hasil);
                }
            });
            btnClear.setOnClickListener(v -> {
                edAngka1.setText("");
                edAngka2.setText("");
                txtHasil.setText("Hasil : ");
            });
        }
    }

