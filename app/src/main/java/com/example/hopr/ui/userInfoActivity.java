package com.example.hopr.ui;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.hopr.R;
import com.google.firebase.FirebaseApp;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;

public class userInfoActivity extends AppCompatActivity {
    Button button;
    EditText phone, username;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_userinfo);

        //Entry point of Firebase SDK
        FirebaseApp.initializeApp(this);
        //If user is already verified
        userIsLoggedIn();

        phone = findViewById(R.id.phoneno);
        username = findViewById(R.id.username);
        button = findViewById(R.id.submitinfo);
        button.setOnClickListener(view -> {
            Toast.makeText(getApplicationContext(), "Information Submitted Successfully!",
                    Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(userInfoActivity.this, otpActivity.class);
            intent.putExtra("PHONE", "+91" + phone.getText().toString());
            intent.putExtra("NAME", username.getText().toString());
            startActivity(intent);
            finish();
        });
    }

    private void userIsLoggedIn() {
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if(user != null) {
            Intent intent = new Intent(getApplicationContext(), mainActivity.class);
            startActivity(intent);
            finish();
        }
    }
}