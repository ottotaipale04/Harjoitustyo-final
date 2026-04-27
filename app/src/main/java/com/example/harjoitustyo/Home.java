package com.example.harjoitustyo;

public class Home extends Storage{
    public void  createLutemon(Lutemon lutemon) {
        addLutemon(lutemon);
    }

    @Override
    public void addLutemon(Lutemon lutemon) {
        lutemon.heal();
        super.addLutemon(lutemon);
    }
}
