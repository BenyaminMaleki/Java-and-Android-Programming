package com.maleki.exercise6;

import android.os.Bundle;
import android.widget.*;
import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 35, 35, 35);

        TextView title = new TextView(this);
        title.setText("Equation Solver");
        title.setTextSize(26);

        EditText aInput = new EditText(this);
        aInput.setHint("Enter coefficient a");
        aInput.setInputType(8194 | 4096);

        EditText bInput = new EditText(this);
        bInput.setHint("Enter coefficient b");
        bInput.setInputType(8194 | 4096);

        EditText cInput = new EditText(this);
        cInput.setHint("Enter coefficient c (quadratic only)");
        cInput.setInputType(8194 | 4096);

        Button linearButton = new Button(this);
        linearButton.setText("Solve Linear Equation");

        Button quadraticButton = new Button(this);
        quadraticButton.setText("Solve Quadratic Equation");

        TextView result = new TextView(this);
        result.setTextSize(18);

        linearButton.setOnClickListener(v -> {
            try {
                double a = Double.parseDouble(
                        aInput.getText().toString().trim());

                double b = Double.parseDouble(
                        bInput.getText().toString().trim());

                result.setText(EquationSolver.solveLinear(a, b));

            } catch (NumberFormatException e) {
                result.setText("Please enter valid coefficients!");
            }
        });

        quadraticButton.setOnClickListener(v -> {
            try {
                double a = Double.parseDouble(
                        aInput.getText().toString().trim());

                double b = Double.parseDouble(
                        bInput.getText().toString().trim());

                double c = Double.parseDouble(
                        cInput.getText().toString().trim());

                result.setText(EquationSolver.solveQuadratic(a, b, c));

            } catch (NumberFormatException e) {
                result.setText("Please enter valid coefficients!");
            }
        });

        layout.addView(title);
        layout.addView(aInput);
        layout.addView(bInput);
        layout.addView(cInput);
        layout.addView(linearButton);
        layout.addView(quadraticButton);
        layout.addView(result);

        setContentView(layout);
    }
}

// Class for solving equations
class EquationSolver {

    // First-degree equation: ax + b = 0
    public static String solveLinear(double a, double b) {

        if (a == 0) {
            if (b == 0) {
                return "Infinite solutions!";
            }
            return "No solution!";
        }

        double x = -b / a;

        return "Linear equation solution:\nx = " + x;
    }

    // Second-degree equation: ax² + bx + c = 0
    public static String solveQuadratic(
            double a, double b, double c) {

        if (a == 0) {
            return solveLinear(b, c);
        }

        double delta = b * b - 4 * a * c;

        if (delta > 0) {

            double x1 = (-b + Math.sqrt(delta)) / (2 * a);
            double x2 = (-b - Math.sqrt(delta)) / (2 * a);

            return "Two real solutions:\nx1 = " +
                    x1 + "\nx2 = " + x2;

        } else if (delta == 0) {

            double x = -b / (2 * a);

            return "One repeated solution:\nx = " + x;

        } else {

            return "No real solutions!";
        }
    }
}
