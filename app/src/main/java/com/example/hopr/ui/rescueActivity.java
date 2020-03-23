package com.example.hopr.ui;
import android.content.DialogInterface;
import android.content.Intent;

import android.os.Bundle;
import android.view.ContextThemeWrapper;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import com.example.hopr.R;
import java.util.Objects;
public class rescueActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rescue);
        Toolbar toolbar;
        toolbar = (Toolbar) findViewById(R.id.toolbar);
        if(toolbar!= null)
        {
            toolbar.setTitle("Rescue Request");
            setSupportActionBar(toolbar);
        }
        Objects.requireNonNull(getSupportActionBar()).setDisplayHomeAsUpEnabled(true);

        AlertDialog.Builder alertDialog = new AlertDialog.Builder(new ContextThemeWrapper(rescueActivity.this, R.style.AlertDialogButton));
        alertDialog.setCancelable(false);
        // Setting Dialog Title
        alertDialog.setTitle("Allow Hopr to access your location?");

        // Setting Dialog Message
        alertDialog.setMessage("This allows you to share your location to other users to provide you rescue.");
        // Setting Icon to Dialog
        alertDialog.setIcon(R.drawable.g);


        // Setting Positive "Yes" Button
        alertDialog.setPositiveButton("Yes", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog,int which) {

                // Write your code here to invoke Yes event
                Toast.makeText(getApplicationContext(), "Sharing Current Location", Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(rescueActivity.this, mainActivity.class);
                startActivity(intent);
                finish();
            }
        });
        alertDialog.setNeutralButton("Cancel", new DialogInterface.OnClickListener() {
            public void onClick(DialogInterface dialog, int which) {
                Toast.makeText(getApplicationContext(), "You clicked on Cancel",
                        Toast.LENGTH_SHORT).show();
                Intent intent = new Intent(rescueActivity.this, mainActivity.class);
                startActivity(intent);
                finish();
                }
        });
        // Showing Alert Message
        alertDialog.show();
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