package com.maleki.miniproject;

import android.content.Intent;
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

        Button clearButton = findViewById(R.id.clearButton);
        Button loginButton = findViewById(R.id.loginButton);

        clearButton.setOnClickListener(v -> {
            usernameInput.setText("");
            passwordInput.setText("");
        });

        loginButton.setOnClickListener(v -> {

            String username = usernameInput.getText().toString().trim();
            String password = passwordInput.getText().toString();

            if (username.equals("admin") && password.equals("1234")) {

                Toast.makeText(this, "Login successful!",
                        Toast.LENGTH_SHORT).show();

                Intent intent = new Intent(
                        LoginActivity.this, MainActivity.class);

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
