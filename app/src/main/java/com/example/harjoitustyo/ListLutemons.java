package com.example.harjoitustyo;

import android.os.Bundle;
import android.view.View;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;
import androidx.recyclerview.widget.RecyclerView;

public class ListLutemons extends RecyclerView.ViewHolder {
    TextView nameColor, attackTxt, defenseTxt, healthTxt, experienceTxt, winsTxt, trainDays;

    public ListLutemons(@NonNull View itemView) {
        super(itemView);
        nameColor = itemView.findViewById(R.id.nameColor);
        attackTxt = itemView.findViewById(R.id.atkTxt);
        defenseTxt = itemView.findViewById(R.id.defTxt);
        healthTxt = itemView.findViewById(R.id.healthTxt);
        experienceTxt = itemView.findViewById(R.id.expTxt);
        winsTxt = itemView.findViewById(R.id.victoryTxt);
        trainDays = itemView.findViewById(R.id.trainDays);
    }
}