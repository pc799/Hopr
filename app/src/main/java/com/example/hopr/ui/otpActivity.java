package com.example.hopr.ui;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.AppCompatEditText;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.Toast;

import com.example.hopr.R;

public class otpActivity extends AppCompatActivity {
    TextView tv;
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_otp);
        tv = (TextView)findViewById(R.id.resend);
        button = (Button)findViewById(R.id.submitotp);
        tv.setOnClickListener(v -> {
            // Resend OTP
        });
        button.setOnClickListener(view -> {
            Toast.makeText(getApplicationContext(), "Phone Number Verified Successfully!",
                    Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(otpActivity.this, mainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}
