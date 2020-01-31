package com.example.myfirstapp;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import com.example.myfirstapp.ui.MainActivity;
public class splashScreen extends AppCompatActivity
{
    Thread bg= new Thread()
    {
        public void run()
        {
            try
            {
                Thread.sleep(4000);
                Intent obj = new Intent(splashScreen.this, MainActivity.class);
                startActivity(obj);
                finish();
            }
            catch (Exception ex)
            {
                ex.printStackTrace();
            }
        }
    };
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.splash_screen);
        bg.start();
    }
}
