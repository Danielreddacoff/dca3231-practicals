package com.example.interestcalculator;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etPrincipal, etRate, etTime;
    Button btnCalculate;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etPrincipal = findViewById(R.id.etPrincipal);
        etRate = findViewById(R.id.etRate);
        etTime = findViewById(R.id.etTime);
        btnCalculate = findViewById(R.id.btnCalculate);
        tvResult = findViewById(R.id.tvResult);

        btnCalculate.setOnClickListener(v -> {
            String pStr = etPrincipal.getText().toString().trim();
            String rStr = etRate.getText().toString().trim();
            String tStr = etTime.getText().toString().trim();

            if (pStr.isEmpty() || rStr.isEmpty() || tStr.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            double principal = Double.parseDouble(pStr);
            double rate = Double.parseDouble(rStr);
            double time = Double.parseDouble(tStr);

            // Simple Interest = (P * R * T) / 100
            double simpleInterest = (principal * rate * time) / 100;

            tvResult.setText(String.format("Simple Interest: %.2f", simpleInterest));
        });
    }
}
