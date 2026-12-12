package com.maleki.exercise8;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.activity.ComponentActivity;

public class LoginActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        EditText usernameInput = findViewById(R.id.usernameInput);
        EditText passwordInput = findViewById(R.id.passwordInput);
        Button loginButton = findViewById(R.id.loginButton);

        loginButton.setOnClickListener(v -> {

            String username =
                    usernameInput.getText().toString().trim();

            String password =
                    passwordInput.getText().toString();

            if (username.equals("admin") &&
                    password.equals("1234")) {

                SharedPreferences preferences =
                        getSharedPreferences("NotebookPrefs", MODE_PRIVATE);

                preferences.edit()
                        .putBoolean("isLoggedIn", true)
                        .apply();

                Toast.makeText(this,
                        "Login successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent =
                        new Intent(this, MainActivity.class);

                startActivity(intent);
                finish();

            } else {
                Toast.makeText(this,
                        "Incorrect username or password!",
                        Toast.LENGTH_SHORT).show();
            }
        });
    }
}
