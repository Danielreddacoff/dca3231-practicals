package com.example.cmtoinches;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etCm;
    Button btnConvert;
    TextView tvResult;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etCm = findViewById(R.id.etCm);
        btnConvert = findViewById(R.id.btnConvert);
        tvResult = findViewById(R.id.tvResult);

        btnConvert.setOnClickListener(v -> {
            String cmStr = etCm.getText().toString().trim();

            if (cmStr.isEmpty()) {
                Toast.makeText(MainActivity.this, "Please enter a value", Toast.LENGTH_SHORT).show();
                return;
            }

            double cm = Double.parseDouble(cmStr);
            // 1 inch = 2.54 cm
            double inches = cm / 2.54;

            tvResult.setText(String.format("Result in Inches: %.2f", inches));
        });
    }
}
