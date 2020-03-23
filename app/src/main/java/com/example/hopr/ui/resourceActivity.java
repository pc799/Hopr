package com.example.hopr.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.hopr.R;
import java.util.Objects;

public class resourceActivity extends AppCompatActivity {
    Toolbar toolbar;
    CheckBox checkBox;
    Button button;
    EditText editText, editText1;
    ProgressBar progressBar;
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_request);
        progressBar = (ProgressBar) findViewById(R.id.progbar);
        progressBar.setVisibility(View.INVISIBLE);
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        checkBox = (CheckBox) findViewById(R.id.chkOther);
        editText = (EditText) findViewById(R.id.othertext);
        editText.setVisibility(View.GONE);
        editText1 = (EditText) findViewById(R.id.textbox);
            if (toolbar != null) {
                toolbar.setTitle("Resource Request");
                setSupportActionBar(toolbar);
                Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);
                toolbar.setNavigationOnClickListener(view -> {
                    Intent intent = new Intent(resourceActivity.this, mainActivity.class);
                    startActivity(intent);
                    finish();
                });
            }
            button = (Button) findViewById(R.id.request);
            button.setOnClickListener(view -> {
                progressBar.setVisibility(View.VISIBLE);
                Toast.makeText(getApplicationContext(), "Request sent successfully!",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(resourceActivity.this, mainActivity.class);
                startActivity(intent);
                finish();
            });
            checkBox.setOnClickListener(v -> {
                if (checkBox.isChecked()) {
                    editText.setVisibility(View.VISIBLE);
                } else if (!checkBox.isChecked()) {
                    editText.setVisibility(View.GONE);
                }
            });
    }
    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.menu_main, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem item) {
        // Handle item selection
        switch (item.getItemId()) {
            case R.id.action_settings:
                Intent intent1 =new Intent(this,settingsActivity.class);
                startActivity(intent1);
                return true;
            default:
                return super.onOptionsItemSelected(item);
        }
    }
}
