package com.example.drw2;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    private EditText num1;
    private EditText num2;
    private Button add, sub, mul, div;
    private TextView answer;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        WindowCompat.enableEdgeToEdge(getWindow());
        setContentView(R.layout.activity_main);
        num1 = (EditText) findViewById(R.id.editTextNumber2);
        num2 = (EditText) findViewById(R.id.editTextNumber3);
        add = (Button) findViewById(R.id.Addbutton);
        sub = (Button) findViewById(R.id.Subbutton);
        mul = (Button) findViewById(R.id.Mulbutton);
        div = (Button) findViewById(R.id.Divbutton);
        answer = (TextView) findViewById(R.id.textView3);

        add.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View y) {
                int number1 = Integer.parseInt(num1.getText().toString());
                int number2 = Integer.parseInt(num2.getText().toString());
                int sum = number1 + number2;
                answer.setText("The Answer is " + String.valueOf(sum));
            };

        });
        sub.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View y) {
                int number1 = Integer.parseInt(num1.getText().toString());
                int number2 = Integer.parseInt(num2.getText().toString());
                int sum = number1 - number2;
                answer.setText("The Answer is " + String.valueOf(sum));
            };

        });
        mul.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View y) {
                int number1 = Integer.parseInt(num1.getText().toString());
                int number2 = Integer.parseInt(num2.getText().toString());
                int sum = number1 * number2;
                answer.setText("The Answer is " + String.valueOf(sum));
            };

        });
        div.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View y) {
                int number1 = Integer.parseInt(num1.getText().toString());
                int number2 = Integer.parseInt(num2.getText().toString());
                int sum = number1 / number2;
                answer.setText("The Answer is " + String.valueOf(sum));
            };

        });


    }
}