package com.example.harjoitustyo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;


import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class TrainingActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.training_area);

        LutemonManager manager = LutemonManager.getInstance();
        ArrayList<Lutemon> training = manager.getTrainingArea().listLutemonsArrayList();

        Spinner lutemonSpinner = findViewById(R.id.spinnerLutemonTrain);
        Button trainButton = findViewById(R.id.trainButton);

        if (training.isEmpty()) {

            finish();
            return;
        }

        ArrayList<String> labelsList = new ArrayList<>();

        for (Lutemon lut : training) {
            String label = lut.getName() + ", " + lut.getColor() + ", ATK: " + lut.attack() + ", DEF: " + lut.defense() + ", Training days: " + lut.getTrainingDays();
            labelsList.add(label);
        }

        String[] labels = labelsList.toArray(new String[0]);

        lutemonSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, labels));

        trainButton.setOnClickListener(v -> {
            Lutemon l = training.get(lutemonSpinner.getSelectedItemPosition());
            manager.getTrainingArea().train(l);
            finish();
        });
    }
}