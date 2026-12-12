package com.maleki.exercise5;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    // Generic method using T
    public <T> String displayT(T value) {
        return "Using T: " + value;
    }

    // Generic method using E
    public <E> String displayE(E value) {
        return "Using E: " + value;
    }

    // Generic method using F
    public <F> String displayF(F value) {
        return "Using F: " + value;
    }

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("Java Generic Methods");
        title.setTextSize(24);

        TextView result = new TextView(this);
        result.setTextSize(20);

        String output =
                displayT(100) + "\n\n" +
                        displayE("Hello Java") + "\n\n" +
                        displayF(25.5);

        result.setText(output);

        layout.addView(title);
        layout.addView(result);

        setContentView(layout);
    }
}
