package com.example.currencyconverter;
import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;
public class MainActivity extends AppCompatActivity {

    Spinner fromSpinner, toSpinner;
    EditText amountInput;
    TextView resultView;
    Button convertButton;

    HashMap<String, Double> currencyRates;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        fromSpinner = findViewById(R.id.fromSpinner);
        toSpinner = findViewById(R.id.toSpinner);
        amountInput = findViewById(R.id.amountInput);
        resultView = findViewById(R.id.resultView);
        convertButton = findViewById(R.id.convertButton);

        String[] currencies = {"USD", "EUR", "INR", "JPY"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, currencies);
        fromSpinner.setAdapter(adapter);
        toSpinner.setAdapter(adapter);

        currencyRates = new HashMap<>();
        currencyRates.put("USD", 1.0);
        currencyRates.put("EUR", 0.91);
        currencyRates.put("INR", 83.5);
        currencyRates.put("JPY", 156.2);

        convertButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View view) {
                String from = fromSpinner.getSelectedItem().toString();
                String to = toSpinner.getSelectedItem().toString();
                String amountStr = amountInput.getText().toString();

                if (amountStr.isEmpty()) {
                    Toast.makeText(MainActivity.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                    return;
                }

                double amount = Double.parseDouble(amountStr);
                double result = amount * (currencyRates.get(to) / currencyRates.get(from));

                resultView.setText(String.format("%.2f %s", result, to));
package com.example.currencyconverter;

import android.os.Bundle;
import android.view.View;
import android.widget.*;
import androidx.appcompat.app.AppCompatActivity;
import java.util.HashMap;

                public class MainActivity extends AppCompatActivity {

                    Spinner fromSpinner, toSpinner;
                    EditText amountInput;
                    TextView resultView;
                    Button convertButton;

                    HashMap<String, Double> currencyRates;

                    @SuppressLint("MissingInflatedId")
                    @Override
                    protected void onCreate(Bundle savedInstanceState) {
                        super.onCreate(savedInstanceState);
                        setContentView(R.layout.activity_main);

                        fromSpinner = findViewById(R.id.fromSpinner);
                        toSpinner = findViewById(R.id.toSpinner);
                        amountInput = findViewById(R.id.amountInput);
                        resultView = findViewById(R.id.resultView);
                        convertButton = findViewById(R.id.convertButton);

                        String[] currencies = {"USD", "EUR", "INR", "JPY"};
                        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, currencies);
                        fromSpinner.setAdapter(adapter);
                        toSpinner.setAdapter(adapter);

                        currencyRates = new HashMap<>();
                        currencyRates.put("USD", 1.0);
                        currencyRates.put("EUR", 0.91);
                        currencyRates.put("INR", 83.5);
                        currencyRates.put("JPY", 156.2);

                        convertButton.setOnClickListener(new View.OnClickListener() {
                            @Override
                            public void onClick(View view) {
                                String from = fromSpinner.getSelectedItem().toString();
                                String to = toSpinner.getSelectedItem().toString();
                                String amountStr = amountInput.getText().toString();

                                if (amountStr.isEmpty()) {
                                    Toast.makeText(MainActivity.this, "Please enter an amount", Toast.LENGTH_SHORT).show();
                                    return;
                                }

                                double amount = Double.parseDouble(amountStr);
                                double result = amount * (currencyRates.get(to) / currencyRates.get(from));

                                resultView.setText(String.format("%.2f %s", result, to));




