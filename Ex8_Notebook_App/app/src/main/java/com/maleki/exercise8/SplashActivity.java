package com.maleki.exercise8;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.ComponentActivity;

public class SplashActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_splash);

        new Handler(Looper.getMainLooper()).postDelayed(() -> {

            SharedPreferences preferences =
                    getSharedPreferences("NotebookPrefs", MODE_PRIVATE);

            boolean isLoggedIn =
                    preferences.getBoolean("isLoggedIn", false);

            Intent intent;

            if (isLoggedIn) {
                intent = new Intent(this, MainActivity.class);
            } else {
                intent = new Intent(this, LoginActivity.class);
            }

            startActivity(intent);
            finish();

        }, 2000);
    }
}
