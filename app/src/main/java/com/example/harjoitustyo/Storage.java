package com.example.harjoitustyo;

import android.content.SyncStatusObserver;

import java.util.ArrayList;
import java.util.HashMap;

public class Storage {
    HashMap<Integer, Lutemon> lutemons = new HashMap<>();

    public void addLutemon(Lutemon lutemon) {
        lutemons.put(lutemon.id, lutemon);
    }

    public Lutemon removeLutemon(int id) {
        return lutemons.remove(id);
    }

    public Lutemon getLutemon(int id) {
        return lutemons.get(id);
    }

    public ArrayList<Lutemon> listLutemonsArrayList() {
        return new ArrayList<>(lutemons.values());
    }

}
