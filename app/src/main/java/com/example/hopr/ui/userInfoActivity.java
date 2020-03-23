package com.example.hopr.ui;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hopr.R;

public class userInfoActivity extends AppCompatActivity {
    Button button;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_userinfo);
        button = (Button) findViewById(R.id.submitinfo);
        button.setOnClickListener(view -> {
            Toast.makeText(getApplicationContext(), "Information Submitted Successfully!",
                    Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(userInfoActivity.this, mainActivity.class);
            startActivity(intent);
            finish();
        });
    }
}