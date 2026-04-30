package com.example.belajarandroid_10pplg2;

import android.os.Bundle;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class RegisterResults extends AppCompatActivity {

    TextView tvYourEmail;
    TextView tvYourPw;
    TextView tvConfirmPassword;
    TextView tvPhoneNum;
    TextView tvUsername3;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_register_results);

        tvYourEmail        =  (TextView) findViewById(R.id.tvYourEmail);
        tvYourPw           = (TextView) findViewById(R.id.tvYourPw);
        tvConfirmPassword  = (TextView) findViewById(R.id.tvConfirmPassword);
        tvPhoneNum         = (TextView) findViewById(R.id.tvPhoneNum);
        tvUsername3        = (TextView) findViewById(R.id.tvUsername3);

        String email           = getIntent().getStringExtra("Email : ");
        String password        = getIntent().getStringExtra("Password : ");
        String confirmPassword = getIntent().getStringExtra("Confirm Password : ");
        String PhoneNum        = getIntent().getStringExtra("Phone Number : ");
        String username        = getIntent().getStringExtra("Username : ");

        tvYourEmail.setText("Email : " + email);
        tvYourPw.setText("Password : " + password);
        tvConfirmPassword.setText("Confirm Password : " + confirmPassword);
        tvPhoneNum.setText("Phone Number : " + PhoneNum);
        tvUsername3.setText("Username : "+ username);

    }
}