package com.example.harjoitustyo;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class LutemonManager {
    private static LutemonManager instance = null;

    private Home home;
    private TrainingArea trainingArea;
    private BattleField battleField;

    private LutemonManager() {
        home = new Home();
        trainingArea = new TrainingArea();
        battleField = new BattleField();
    }

    public static LutemonManager getInstance() {
        if (instance == null) {
            instance = new LutemonManager();
        }
        return instance;
    }

    private Storage findStorage(int id) {
        if (home.lutemons.containsKey(id)) {
            return home;
        }
        if (trainingArea.lutemons.containsKey(id)) {
            return trainingArea;
        }
        if (battleField.lutemons.containsKey(id)) {
            return battleField;
        }
        return null;
    }

    private boolean move(int id, Storage destination) {
        Storage source = findStorage(id);

        if (source == null) {
            return false;
        }

        Lutemon l = source.removeLutemon(id);
        destination.addLutemon(l);
        return true;
    }

    public boolean moveToHome(int id) {
        return move(id, home);
    }

    public boolean moveToTraining(int id) {
        return move(id, trainingArea);

    }
    public boolean moveToBattleField(int id) {
        return move(id, battleField);
    }

    public Home getHome() {
        return home;
    }
    public TrainingArea getTrainingArea() {
        return trainingArea;
    }
    public BattleField getBattleField() {
        return battleField;
    }

    public ArrayList<Lutemon> getLutemons() {
        ArrayList<Lutemon> all = new ArrayList<>();
        all.addAll(home.listLutemonsArrayList());
        all.addAll(trainingArea.listLutemonsArrayList());
        all.addAll(battleField.listLutemonsArrayList());
        return all;
    }

    public String locationOf(int id) {
        if (home.lutemons.containsKey(id)) {
            return "Home";
        }
        if (trainingArea.lutemons.containsKey(id)) {
            return "Training Area";
        }
        if (battleField.lutemons.containsKey(id)) {
            return "Battlefield";
        }
        return "Unknown";
    }
}

