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

public class ConfirmRegister extends AppCompatActivity {

    TextView tvEmail;
    TextView tvPassword;
    TextView tvPhoneNum;
    TextView tvUsername2;
    TextView tvConfirm;
    EditText edEmail;
    EditText edEmailPw;
    EditText edPhoneNum;
    EditText edUsername3;
    EditText edConfirm;
    Button btnRegister2;


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_confirm_register);

        tvEmail      = findViewById(R.id.tvEmail);
        tvPassword   = findViewById(R.id.tvPassword);
        tvPhoneNum   = findViewById(R.id.tvPhoneNum);
        tvUsername2  = findViewById(R.id.tvUsername2);
        edEmail      = findViewById(R.id.edEmail);
        edEmailPw    = findViewById(R.id.edEmailPw);
        edPhoneNum   = findViewById(R.id.edPhoneNum);
        edUsername3  = findViewById(R.id.edUsername3);
        btnRegister2 = findViewById(R.id.btnRegister2);
        edConfirm    = findViewById(R.id.edConfirm);

        btnRegister2.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {

                String email    = edEmail.getText().toString();
                String password = edEmailPw.getText().toString();
                String phoneNum = edPhoneNum.getText().toString();
                String username = edUsername3.getText().toString();
                String confirm  = edConfirm.getText().toString();

                if (email.isEmpty() || password.isEmpty() || phoneNum.isEmpty() || username.isEmpty() || confirm.isEmpty()) {
                    Toast.makeText(ConfirmRegister.this, "Please fill in all the registration requirements. ", Toast.LENGTH_SHORT).show();
                    return;
                }
                if (password.length() < 4) {
                    edEmailPw.setError("The password should be more than 4 characters.");
                }
                if (!confirm.equals(password)) {
                    edConfirm.setError("The password does not match.");
                }

                edEmail.setText("");
                edEmailPw.setText("");
                edPhoneNum.setText("");
                edUsername3.setText("");
                edConfirm.setText("");
                Toast.makeText(ConfirmRegister.this, "Register Sukses", Toast.LENGTH_LONG).show();
                Intent intent = new Intent(ConfirmRegister.this, RegisterResults.class);
                intent.putExtra("Email : ", email);
                intent.putExtra("Password : ", password);
                intent.putExtra("Phone Number : ", phoneNum);
                intent.putExtra("Confirm Password : ", confirm);
                intent.putExtra("Username : ", username);
                startActivity(intent);
            }
        });

    }
}