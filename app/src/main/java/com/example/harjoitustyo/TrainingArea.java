package com.example.harjoitustyo;

public class TrainingArea extends Storage{
    public void train(Lutemon lutemon) {
        if (lutemons.containsKey(lutemon.id)) {
            lutemon.addTrainingDay();
        }
    }
}
