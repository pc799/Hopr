package com.example.hopr.ui;
import android.content.Intent;
import android.support.v7.app.AppCompatActivity;
import android.os.Bundle;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.LinearLayout;

import com.example.hopr.R;

public class splashScreen extends AppCompatActivity
{
    LinearLayout splashLayout;
    Animation animFadein;
    Thread bg= new Thread()
    {
        public void run()
        {
            try
            {
                Thread.sleep(2500);
                Intent obj = new Intent(splashScreen.this, mainActivity.class);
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
        splashLayout = (LinearLayout) findViewById(R.id.SplashLayout);
        animFadein = AnimationUtils.loadAnimation(getApplicationContext(), R.anim.fade_in);
        splashLayout.startAnimation(animFadein);
        bg.start();
    }
}