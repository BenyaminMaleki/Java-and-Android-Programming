package com.maleki.exercise3;

import android.os.Bundle;
import android.widget.*;
import android.view.View;
import androidx.activity.ComponentActivity;

import java.util.Arrays;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(40, 40, 40, 40);

        TextView title = new TextView(this);
        title.setText("Bubble Sort and Search");
        title.setTextSize(24);

        EditText arrayInput = new EditText(this);
        arrayInput.setHint("Enter numbers separated by commas");
        arrayInput.setInputType(1);

        Button sortButton = new Button(this);
        sortButton.setText("Sort Array");

        EditText searchInput = new EditText(this);
        searchInput.setHint("Enter number to search");
        searchInput.setInputType(2);

        Button searchButton = new Button(this);
        searchButton.setText("Search");

        TextView result = new TextView(this);
        result.setTextSize(18);

        final int[][] sortedArray = {null};

        sortButton.setOnClickListener(v -> {

            String input = arrayInput.getText().toString().trim();

            if (input.isEmpty()) {
                result.setText("Please enter some numbers!");
                return;
            }

            try {
                String[] parts = input.split(",");
                int[] numbers = new int[parts.length];

                for (int i = 0; i < parts.length; i++) {
                    numbers[i] = Integer.parseInt(parts[i].trim());
                }

                bubbleSort(numbers);

                sortedArray[0] = numbers;

                result.setText("Sorted Array:\n" +
                        Arrays.toString(numbers));

            } catch (NumberFormatException e) {
                result.setText("Please enter valid integers!");
            }
        });

        searchButton.setOnClickListener(v -> {

            if (sortedArray[0] == null) {
                result.setText("Please sort the array first!");
                return;
            }

            String input = searchInput.getText().toString().trim();

            if (input.isEmpty()) {
                result.setText("Please enter a number to search!");
                return;
            }

            try {
                int target = Integer.parseInt(input);

                int index = Arrays.binarySearch(
                        sortedArray[0], target);

                if (index >= 0) {
                    result.setText("Number found at index: " + index);
                } else {
                    result.setText("Number not found!");
                }

            } catch (NumberFormatException e) {
                result.setText("Please enter a valid integer!");
            }
        });

        layout.addView(title);
        layout.addView(arrayInput);
        layout.addView(sortButton);
        layout.addView(searchInput);
        layout.addView(searchButton);
        layout.addView(result);

        setContentView(layout);
    }

    // Bubble Sort algorithm
    public void bubbleSort(int[] array) {

        int n = array.length;

        for (int i = 0; i < n - 1; i++) {

            for (int j = 0; j < n - i - 1; j++) {

                if (array[j] > array[j + 1]) {

                    int temp = array[j];
                    array[j] = array[j + 1];
                    array[j + 1] = temp;
                }
            }
        }
    }
}
