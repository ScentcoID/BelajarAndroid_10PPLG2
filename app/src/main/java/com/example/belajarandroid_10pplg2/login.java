package com.example.belajarandroid_10pplg2;

import android.content.Intent;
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

public class login extends AppCompatActivity {

    Button btnLogin4;
    EditText edUsername3;
    TextView tvUsername;
    TextView tvPasword;
    EditText edPassword2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_login);

        btnLogin4 = findViewById(R.id.btnLogin4);
        tvUsername  = findViewById(R.id.tvUsername);
        tvPasword   = findViewById(R.id.tvPasword);
        edPassword2 = findViewById(R.id.edPassword2);
        edUsername3 = findViewById(R.id.edUsername3);

        btnLogin4.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String username = edUsername3.getText().toString();
                String password = edPassword2.getText().toString();

                if(username.equals("Arya") && password.equals("arya")) {
                    Toast.makeText(login.this, "sukses login", Toast.LENGTH_SHORT).show();
                    Intent intent = new Intent(login.this, Homepage.class);
                    intent.putExtra("namauser", username);
                    startActivity(intent);

                }else {
                    Toast.makeText(login.this, "gagal login", Toast.LENGTH_SHORT).show();
                }

            }
        });



    }
}