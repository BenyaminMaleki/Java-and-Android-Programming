package com.maleki.exercise4;

import android.os.Bundle;
import android.widget.*;
import androidx.activity.ComponentActivity;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 35, 35, 35);

        TextView title = new TextView(this);
        title.setText("Iterator vs For-each");
        title.setTextSize(24);

        Button forEachButton = new Button(this);
        forEachButton.setText("Test For-each");

        Button iteratorButton = new Button(this);
        iteratorButton.setText("Test Iterator");

        TextView result = new TextView(this);
        result.setTextSize(17);

        forEachButton.setOnClickListener(v -> {

            ArrayList<Integer> numbers =
                    new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

            StringBuilder output = new StringBuilder();

            try {

                for (Integer number : numbers) {

                    if (number == 3) {
                        numbers.remove(number);
                    }
                }

                output.append("For-each completed.\n");
                output.append(numbers);

            } catch (Exception e) {

                output.append("Exception: ");
                output.append(e.getClass().getSimpleName());
                output.append("\n");
                output.append("Removing directly during for-each is unsafe.");
            }

            result.setText(output.toString());
        });

        iteratorButton.setOnClickListener(v -> {

            ArrayList<Integer> numbers =
                    new ArrayList<>(Arrays.asList(1, 2, 3, 4, 5));

            Iterator<Integer> iterator = numbers.iterator();

            while (iterator.hasNext()) {

                Integer number = iterator.next();

                if (number == 3) {
                    iterator.remove();
                }
            }

            result.setText(
                    "Iterator completed successfully!\n" +
                            "Final list: " + numbers
            );
        });

        layout.addView(title);
        layout.addView(forEachButton);
        layout.addView(iteratorButton);
        layout.addView(result);

        setContentView(layout);
    }
}
