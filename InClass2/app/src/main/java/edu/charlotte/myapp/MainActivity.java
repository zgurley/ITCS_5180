// Assignment 01, in class 2, Carson Jones and Zachary Gurley

package edu.charlotte.myapp;

import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity{

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);







            return insets;

        });

        EditText initialText = findViewById(R.id.editTextInitalNumber);
        String temp= initialText.getText().toString();
        if( temp.isEmpty()){}
        else{

        }
        double initialValue = Double.parseDouble(temp);
        Log.d("amount", "onCreate: " + initialValue);

        TextView tipAmount = findViewById(R.id.textViewTipAmount);
        TextView totalAmount = findViewById(R.id.textViewTotalAmount);


            findViewById(R.id.button10).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        double initialValue = Double.parseDouble(initialText.getText().toString());
                        double tipPercent = 0.0;
                        double tip, totalAmountDouble;
                        tipPercent = 0.1;
                        tip = initialValue * tipPercent;
                        totalAmountDouble = initialValue + tip;
                        Log.d("Amounts", "onClick: " + totalAmountDouble);
                        String tipString = Double.toString(tip);
                        tipAmount.setText(tipString);
                        String totalString = Double.toString(totalAmountDouble);
                        totalAmount.setText(totalString);
                    } catch (Exception e) {
                        Toast.makeText(getApplicationContext(), "Please enter a value", Toast.LENGTH_LONG).show();
                    }


                }
            });
            findViewById(R.id.button15).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        double initialValue = Double.parseDouble(initialText.getText().toString());
                        double tipPercent = 0.0;
                        double tip, totalAmountDouble;
                        tipPercent = 0.15;
                        tip = initialValue * tipPercent;
                        totalAmountDouble = initialValue + tip;
                        Log.d("Amounts", "onClick: " + totalAmountDouble);
                        String tipString = Double.toString(tip);
                        tipAmount.setText(tipString);
                        String totalString = Double.toString(totalAmountDouble);
                        totalAmount.setText(totalString);
                    } catch (Exception e) {
                        Toast.makeText(getApplicationContext(), "Please enter a value", Toast.LENGTH_LONG).show();
                    }
                }
            });
            findViewById(R.id.button18).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    try {
                        double initialValue = Double.parseDouble(initialText.getText().toString());
                        double tipPercent = 0.0;
                        double tip, totalAmountDouble;
                        tipPercent = 0.18;
                        tip = initialValue * tipPercent;
                        totalAmountDouble = initialValue + tip;
                        Log.d("Amounts", "onClick: " + totalAmountDouble);
                        String tipString = Double.toString(tip);
                        tipAmount.setText(tipString);
                        String totalString = Double.toString(totalAmountDouble);
                        totalAmount.setText(totalString);
                    } catch (Exception e) {
                        Toast.makeText(getApplicationContext(), "Please enter a value", Toast.LENGTH_LONG).show();
                    }
                }
            });
            findViewById(R.id.buttonClear).setOnClickListener(new View.OnClickListener() {
                @Override
                public void onClick(View v) {
                    initialText.setText("");
                    tipAmount.setText("");
                    totalAmount.setText("");
                }
            });





    }
}