package com.maleki.exercise1;

import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        int C = 5;

        StringBuilder result = new StringBuilder();

        result.append("Post-increment (C++):\n");
        result.append("Value: ").append(C++).append("\n");
        result.append("After increment: ").append(C).append("\n\n");

        C = 5;

        result.append("Pre-increment (++C):\n");
        result.append("Value: ").append(++C).append("\n");
        result.append("After increment: ").append(C).append("\n\n");

        C = 5;

        result.append("C = C + 1:\n");
        result.append("Value: ").append(C = C + 1).append("\n");
        result.append("After assignment: ").append(C);

        TextView textView = new TextView(this);
        textView.setText(result.toString());
        textView.setTextSize(20);
        textView.setPadding(32, 32, 32, 32);

        setContentView(textView);
    }
}
