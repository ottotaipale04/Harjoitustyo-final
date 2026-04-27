package com.example.harjoitustyo;

import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;


import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class BattleActivity extends AppCompatActivity {


    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.battle_field);

        LutemonManager manager = LutemonManager.getInstance();
        ArrayList<Lutemon> battle = manager.getBattleField().listLutemonsArrayList();

        Spinner spinnerA = findViewById(R.id.spinnerFighterA);
        Spinner spinnerB = findViewById(R.id.spinnerFighterB);
        Button fight = findViewById(R.id.battle);
        TextView log = findViewById(R.id.txtBattleLog);

        if (battle.size() < 2) {
            finish();
            return;
        }

        ArrayList<String> labelsList = new ArrayList<>();

        for (Lutemon lut : battle) {
            String label = lut.getName() + " [" + manager.locationOf(lut.id) + "]";
            labelsList.add(label);
        }

        String[] labels = labelsList.toArray(new String[0]);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, labels);
        spinnerA.setAdapter(adapter);
        spinnerB.setAdapter(adapter);
        spinnerB.setSelection(1);

        fight.setOnClickListener(v -> {
            int idA = spinnerA.getSelectedItemPosition();
            int idB = spinnerB.getSelectedItemPosition();

            if (idA == idB) {
                finish();
                return;
            }

            Lutemon a = battle.get(idA);
            Lutemon b = battle.get(idB);

            manager.getBattleField().fight(a, b, log);

            Lutemon winner;
            Lutemon loser;
            if (a.isAlive()) {
                winner = a;
                loser = b;
            } else {
                winner = b;
                loser = a;
            }
        manager.getBattleField().removeLutemon(loser.id);
        manager.moveToHome(winner.id);

        });
    }
}