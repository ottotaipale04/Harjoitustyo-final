package com.example.harjoitustyo;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddLutemonActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.home);

        EditText giveName = findViewById(R.id.giveName);
        Spinner spinner = findViewById(R.id.giveType);
        Button createLutemonBtn = findViewById(R.id.createButton);

        String[] types = {"White", "Green", "Pink", "Orange", "Black"};
        spinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, types));

        createLutemonBtn.setOnClickListener(v -> {
            String name = giveName.getText().toString();
            if (name.isEmpty()) {
                return;
            }
            String type = spinner.getSelectedItem().toString();
            Lutemon lut = buildLutemon(type, name);
            LutemonManager.getInstance().getHome().createLutemon(lut);
            finish();
        });
    }

    private Lutemon buildLutemon(String type, String name) {
        switch (type) {
            case "Green":
                return new Green(name, "Green");
            case "Pink":
                return new Pink(name, "Pink");
            case "Orange":
                return new Orange(name, "Orange");
            case "Black":
                return new Black(name, "Black");
            default:
                return new White(name, "White");
        }
    }
}