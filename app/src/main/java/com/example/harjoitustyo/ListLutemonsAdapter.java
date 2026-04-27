package com.example.harjoitustyo;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class ListLutemonsAdapter extends RecyclerView.Adapter<ListLutemons> {
    private Context context;
    private ArrayList<Lutemon> lutemons = new ArrayList<>();

    public ListLutemonsAdapter(Context context, ArrayList<Lutemon> lutemons) {
        this.context = context;
        this.lutemons = lutemons;
    }

    @NonNull
    @Override
    public ListLutemons onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ListLutemons(LayoutInflater.from(context).inflate(R.layout.activity_list_lutemons, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull ListLutemons holder, int position) {
        Lutemon l = lutemons.get(position);

        holder.nameColor.setText(lutemons.get(position).getName() + " - " + lutemons.get(position).getColor());
        holder.attackTxt.setText("ATK - " + l.attack());
        holder.defenseTxt.setText("DEF - " + l.defense());
        holder.healthTxt.setText("HP - " + l.getHealth() + "/" + l.getMaxHealth());
        holder.experienceTxt.setText("EXP - " + l.experience());
        holder.winsTxt.setText("Wins - " + l.wins());
        holder.trainDays.setText("Training Days - " + l.getTrainingDays());
    }

    @Override
    public int getItemCount() {
        return lutemons.size();
    }
}
