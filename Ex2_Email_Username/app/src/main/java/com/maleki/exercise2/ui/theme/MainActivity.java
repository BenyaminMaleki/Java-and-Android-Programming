package com.maleki.exercise2;

import android.os.Bundle;
import android.widget.EditText;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("Email Username Extractor");
        title.setTextSize(24);

        EditText emailInput = new EditText(this);
        emailInput.setHint("Enter your email address");
        emailInput.setInputType(33);

        Button button = new Button(this);
        button.setText("Get Username");

        TextView result = new TextView(this);
        result.setTextSize(20);

        button.setOnClickListener(v -> {

            String email = emailInput.getText().toString().trim();

            if (email.isEmpty()) {
                Toast.makeText(this,
                        "Please enter your email!",
                        Toast.LENGTH_SHORT).show();
            }
            else if (!email.contains("@")) {
                result.setText("Invalid email address!");
            }
            else {
                String username =
                        email.substring(0, email.indexOf("@"));

                result.setText("Your username is: " + username);
            }
        });

        layout.addView(title);
        layout.addView(emailInput);
        layout.addView(button);
        layout.addView(result);

        setContentView(layout);
    }
}
