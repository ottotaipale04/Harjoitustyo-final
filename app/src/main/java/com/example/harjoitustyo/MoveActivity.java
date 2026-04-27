package com.example.harjoitustyo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MoveActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.move_lutemon);

        LutemonManager manager = LutemonManager.getInstance();
        ArrayList<Lutemon> all = manager.getLutemons();

        Spinner lutemonSpinner = findViewById(R.id.spinnerLutemon);
        Spinner moveSpinner = findViewById(R.id.spinnerMove);
        Button moveButton = findViewById(R.id.moveButton);

        if (all.isEmpty()) {
            finish();
            return;
        }

        ArrayList<String> labelsList = new ArrayList<>();

        for (Lutemon lut : all) {
            String label = lut.getName() + " [" + manager.locationOf(lut.id) + "]";
            labelsList.add(label);
        }

        String[] lutemonLabels = labelsList.toArray(new String[0]);

        lutemonSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, lutemonLabels));

        String[] destinations = {"Training Area", "Battlefield", "Home"};
        moveSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, destinations));

        moveButton.setOnClickListener(v -> {
            Lutemon l = all.get(lutemonSpinner.getSelectedItemPosition());
            String mov = destinations[moveSpinner.getSelectedItemPosition()];
            boolean ok;
            switch (mov) {
                case "Training Area":
                    ok = manager.moveToTraining(l.id);
                    break;
                case "Battlefield":
                    ok = manager.moveToBattleField(l.id);
                    break;
                default:
                    ok = manager.moveToHome(l.id);
                    break;
            }
            finish();
        });
    }
}