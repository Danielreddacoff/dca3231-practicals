package com.example.mapintent;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText etAddress;
    Button btnShowMap;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        etAddress = findViewById(R.id.etAddress);
        btnShowMap = findViewById(R.id.btnShowMap);

        btnShowMap.setOnClickListener(v -> {
            String address = etAddress.getText().toString().trim();

            if (TextUtils.isEmpty(address)) {
                Toast.makeText(MainActivity.this, "Please enter an address", Toast.LENGTH_SHORT).show();
                return;
            }

            // Build a geo URI for the given address
            String uriString = "geo:0,0?q=" + Uri.encode(address);
            Uri mapUri = Uri.parse(uriString);

            // Implicit intent to open a map application
            Intent mapIntent = new Intent(Intent.ACTION_VIEW, mapUri);

            if (mapIntent.resolveActivity(getPackageManager()) != null) {
                startActivity(mapIntent);
            } else {
                Toast.makeText(MainActivity.this, "No map application found", Toast.LENGTH_SHORT).show();
            }
        });
    }
}
