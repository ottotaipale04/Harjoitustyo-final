package com.example.harjoitustyo;

public class Lutemon {
    protected String name;
    protected String color;
    protected int attack;
    protected int defense;
    protected int health;
    protected int maxHealth;
    protected int experience;
    protected int id;
    protected int victories;
    protected int trainingDays;
    private static int idCounter = 0;


    @Override
    public String toString() {
        return this.id + ": " + this.color + "\natk: " + this.attack + "\ndef: " + this.defense + "\nHP: " + this.health;
    }

    public Lutemon(String name, String color, int attack, int defense, int health, int maxHealth) {
        this.name = name;
        this.color = color;
        this.attack = attack;
        this.defense = defense;
        this.health = health;
        this.maxHealth = maxHealth;
        this.id = ++idCounter;
    }

    public String getName() {
        return name;
    }

    public String getColor() {
        return color;
    }

    public int getHealth() {
        return health;
    }

    public int getMaxHealth() {
        return maxHealth;
    }

    public int defense() {
        return this.defense;
    }

    public int attack() {
        return this.attack;
    }

    public int takeDamage(Lutemon attacker) {
        int damage = attacker.attack() - (this.defense() / 2);

        if (damage < 0) {
            damage = 0;
        }

        double rng = Math.random(); // randomizez a critical hit

        if (rng >= 0.9) {
            damage += 3;
        } else if (rng >= 0.75) {
            damage += 2;
        } else if (rng >= 0.5 ) {
            damage += 1;
        }

        this.health = this.health - damage;

        if (this.health < 0) {
            this.health = 0;
        }
        return this.health;
    }



    public void heal() {
        this.health = this.maxHealth;
    }

    public void addExperience() { // 1 experience point is either plus one attack or plus one defense
        this.experience++;
        if (Math.random() < 0.5) {
            this.attack++;
        } else {
            this.defense++;
        }
    }

    public int experience() {
        return this.experience;
    }

    public boolean isAlive() {
        return this.health > 0;
    }

    public void addVictory() {
        this.victories++;
    }

    public int wins() {
        return this.victories;
    }

    public void addTrainingDay() {
        this.trainingDays++;
        this.attack++;
        this.defense++;
        this.health++;
        this.maxHealth++;
    }

    public int getTrainingDays() {
        return trainingDays;
    }
}
