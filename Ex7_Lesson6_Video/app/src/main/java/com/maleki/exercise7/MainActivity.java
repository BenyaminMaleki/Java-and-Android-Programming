package com.maleki.exercise7;

import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.activity.ComponentActivity;

public class MainActivity extends ComponentActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        LinearLayout layout = new LinearLayout(this);
        layout.setOrientation(LinearLayout.VERTICAL);
        layout.setPadding(35, 35, 35, 35);

        TextView title = new TextView(this);
        title.setText("Java OOP Practical Example");
        title.setTextSize(24);

        TextView result = new TextView(this);
        result.setTextSize(17);

        StringBuilder output = new StringBuilder();

        // 1. FINAL KEYWORD
        output.append("1. FINAL KEYWORD\n");
        output.append("PI = ").append(AppInfo.PI).append("\n");

        Car car = new Car();
        output.append(car.startEngine()).append("\n\n");

        // 2. ABSTRACT CLASS
        output.append("2. ABSTRACT CLASS\n");

        Dog dog = new Dog("Buddy");

        output.append("Name: ").append(dog.getName()).append("\n");
        output.append("Sound: ").append(dog.makeSound()).append("\n");
        output.append(dog.eat()).append("\n\n");

        // 3. INTERFACE
        output.append("3. INTERFACE\n");
        output.append(dog.play()).append("\n\n");

        // 4. CONCRETE INHERITANCE
        output.append("4. CONCRETE INHERITANCE\n");
        output.append(car.move()).append("\n");

        result.setText(output.toString());

        layout.addView(title);
        layout.addView(result);

        setContentView(layout);
    }
}

// FINAL CLASS AND FINAL VARIABLE
final class AppInfo {
    static final double PI = 3.14;
}

// FINAL METHOD
class Vehicle {

    final String startEngine() {
        return "Engine started!";
    }

    String move() {
        return "Vehicle is moving.";
    }
}

// CONCRETE INHERITANCE
class Car extends Vehicle {
    // Car inherits startEngine() and move().
    // It cannot override the final startEngine() method.
}

// ABSTRACT CLASS
abstract class Animal {

    private String name;

    Animal(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    abstract String makeSound();

    String eat() {
        return "Animal is eating.";
    }
}

// INTERFACE
interface Pet {
    String play();
}

// INHERITANCE + INTERFACE IMPLEMENTATION
class Dog extends Animal implements Pet {

    Dog(String name) {
        super(name);
    }

    @Override
    public String makeSound() {
        return "Woof! Woof!";
    }

    @Override
    public String play() {
        return "Dog is playing.";
    }
}
